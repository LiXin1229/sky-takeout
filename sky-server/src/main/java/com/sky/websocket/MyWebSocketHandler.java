package com.sky.websocket;

import com.alibaba.fastjson2.JSON;
import com.sky.dto.OrderNotifyDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.*;

import java.io.IOException;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Component
public class MyWebSocketHandler implements WebSocketHandler {
	// 保存所有连接的会话
	private final Map<String, WebSocketSession> sessions = new ConcurrentHashMap<>();

	private String extractSid(WebSocketSession session) {
		String path = Objects.requireNonNull(session.getUri()).getPath(); // /ws/123
		return path.substring(path.lastIndexOf('/') + 1);
	}

	@Override
	public void afterConnectionEstablished(WebSocketSession session) {
		String sid = extractSid(session);
		sessions.put(sid, session);
		log.info("[ws] 建立连接: [{}]", sid);
	}

	@Override
	public void handleMessage(WebSocketSession session, WebSocketMessage<?> message) {
		String sid = extractSid(session);
		String payload = message.getPayload().toString();
		log.info("[ws] 接收 {} 的消息: {}", sid, payload);
	}

	@Override
	public void handleTransportError(WebSocketSession session, Throwable exception) throws Exception {
		String sid = extractSid(session);
		sessions.remove(sid);
		log.warn("[ws] 连接异常: [{}]", sid);
	}

	@Override
	public void afterConnectionClosed(WebSocketSession session, CloseStatus closeStatus) throws Exception {
		String sid = extractSid(session);
		sessions.remove(sid);
		log.info("[ws] 连接关闭: [{}]", sid);
	}

	@Override
	public boolean supportsPartialMessages() {
		return false;
	}

	// 向商家广播订单消息 (由于只有一个商家，所以向所有 ws 连接广播)
	public void notifyOrderForAdmin(OrderNotifyDTO orderNotifyDTO) {
		// 构建要发送的消息（避免重复创建）
		String jsonPayload = JSON.toJSONString(orderNotifyDTO);

		// 遍历所有会话并发送
		sessions.forEach((id, s) -> {
			try {
				if (s != null && s.isOpen()) {
					log.info("[ws] jsonPayload: {}", jsonPayload);
					s.sendMessage(new TextMessage(jsonPayload));
				} else {
					// 会话已关闭，清理无效连接
					sessions.remove(id);
					log.warn("[ws] 检测到无效会话，已移除: {}", id);
				}
			} catch (IOException e) {
				// 单个客户端发送失败，不影响其他客户端
				log.error("[ws] 向客户端 {} 广播失败: {}", id, e.getMessage());
				// 尝试移除失效会话
				sessions.remove(id);
			}
		});
	}
}
