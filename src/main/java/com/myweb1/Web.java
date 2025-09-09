package com.myweb1;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Web {
@GetMapping (value="/get")
public String getword() {
	return "Hello World";
}
@GetMapping(value="/get1/{a}")
public String get1(@PathVariable String a)
{return a+" "+"Mathi";
	}

@GetMapping(value="/get2/{b}")
public String get2(@PathVariable String b)
{return b+" "+"get2";
	}

@GetMapping(value="/get2/{a}/{b}")
public List<Integer> get2(@PathVariable int a,@PathVariable int b)
{
	List<Integer>Even1=new ArrayList<>();
	for(int i=a;i<=b;i++) {
	if(i%2==0) {
		Even1.add(i);
	}
}
	return Even1;
	}

@GetMapping(value="/getphone/{s}")
public List<phone> getP(@RequestBody List<phone> p,@PathVariable String s ) {
	List<phone> m=p.stream().filter(x->x.getBrand().equalsIgnoreCase(s)).toList();
	return m;
}
@GetMapping(value="/getwarranty")
public List<phone> getP2(@RequestBody List<phone> p ) {
	List<phone> m=p.stream().filter(x->x.isWarranty()==true).toList();
	return m;
}

@PostMapping("/getDistinct")
public List<String> getDistinctBrands(@RequestBody List<phone> phones) {
    return phones.stream().map(phone::getBrand).filter(Objects::nonNull).map(String::toLowerCase).distinct().toList();                     
}




}
