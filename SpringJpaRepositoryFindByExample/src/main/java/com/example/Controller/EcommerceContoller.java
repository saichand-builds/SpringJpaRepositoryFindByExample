package com.example.Controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.Model.Ecommerce;
import com.example.Service.IEcommerceService;

@Component
public class EcommerceContoller implements CommandLineRunner {

	@Autowired
	private IEcommerceService service;

	@Override
	public void run(String... args) throws Exception {
		System.out.println("Calling Query...");

		// service.fetechProdCompany("Dell").forEach(System.out::println);

		// service.fetechProdCompany("DELL").forEach(System.out::println);

		// service.fetechProdCompany("Dell", 50000.0).forEach(System.out::println);

		// service.fetechProdCompanyAndProduct("RIO",
		// "Mobile").forEach(System.out::println);

		// service.fetechProductCostMinAndMax(10000.0,
		// 30000.0).forEach(System.out::println);

		// service.fetechProductNameILike("%M%").forEach(System.out::println);

		// service.fetechProdctNameAscOrderByCost("Mobile").forEach(System.out::println);

		/*service.fetechProdCompany("RIO").stream().forEach(company -> {
			System.out.println(company);
		});*/

		/*List<Ecommerce> list = service.fetechProdCompany("RIO").stream().collect(Collectors.toList());
		System.out.println(list);
		*/
		// service.CountofCompany("RIO").forEach(System.out::println);

		/*		long count=service.CountofCompany("RIO");
				System.out.println(count);
		*/

		// service.fetechProductCostdetails(30000.0).stream().forEach(ecommerce ->
		// {System.out.println(ecommerce);});

		/*List<Ecommerce> list=service.fetechProductCostdetails(30000.0).stream().collect(Collectors.toList());
		System.out.println(list);*/

		// service.fetechProductCostdetails(30000.0).stream().forEach(System.out::println);

		// service.fetechProductCostdetails(30000.0).stream().forEach(ecommerce ->
		// {System.out.println(ecommerce);});

	}

}
