package com.sky.service.Impl;

import com.sky.entity.AddressBook;
import com.sky.service.AddressBookService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AddressBookServiceImpl implements AddressBookService {
	@Override
	public List<AddressBook> list(AddressBook addressBook) {
		return List.of(AddressBook.builder()
						.id(1L)
						.cityCode("110000")
						.label("家")
						.phone("13281179760")
						.provinceCode("110000")
						.userId(1L)
						.consignee("张三")
						.sex("男")
						.districtCode("110101")
						.detail("北京市东城区东直门")
						.isDefault(1)
						.cityName("北京市")
						.districtName("东城区")
						.provinceName("北京市")
				.build());
	}
}
