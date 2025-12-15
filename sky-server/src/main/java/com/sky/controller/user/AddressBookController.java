package com.sky.controller.user;

import com.sky.entity.AddressBook;
import com.sky.result.Result;
import com.sky.service.AddressBookService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import com.sky.utils.BaseInfoContext;

import java.util.List;

@Slf4j
@RestController("AddressBookController")
@RequestMapping("/user/addressBook")
@RequiredArgsConstructor
@Tag(name = "AddressBookController(user)", description = "地址簿相关接口")
public class AddressBookController {
    private final AddressBookService addressBookService;

    @GetMapping("default")
    public Result<AddressBook> getDefault() {
        AddressBook addressBook = new AddressBook();
        addressBook.setIsDefault(1);
        addressBook.setUserId(BaseInfoContext.getUserId());
        List<AddressBook> list = addressBookService.list(addressBook);

        if (list != null && list.size() == 1) {
            return Result.success(list.get(0));
        }

        return Result.error("没有查询到默认地址");
    }

}
