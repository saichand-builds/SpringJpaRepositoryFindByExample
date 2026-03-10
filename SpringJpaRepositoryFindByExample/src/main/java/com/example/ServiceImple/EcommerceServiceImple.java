package com.example.ServiceImple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Model.Ecommerce;
import com.example.Repo.IEcommerceRepo;
import com.example.Service.IEcommerceService;

@Service("EcommerceServiceImple")
public class EcommerceServiceImple implements IEcommerceService {

	@Autowired
	private IEcommerceRepo Repo;

	/*	@Override
		public List<Ecommerce> fetechProdCompany(String Company) {
			return Repo.findByProdCompany(Company);
		}*/

	/*	@Override
		public List<Ecommerce> fetechProdCompany(String Company) {
			return Repo.findByProdCompanyEquals(Company);
		}*/
	
	/*	@Override
		public List<Ecommerce> fetechProdCompany(String Company) {
			// TODO Auto-generated method stub
			return Repo.findByProdCompanyIgnoreCase(Company);
		}*/
	
	
	/*@Override
	public List<Ecommerce> fetechProdCompany(String Company, Double Cost) {
		// TODO Auto-generated method stub
		return Repo.findByProdCompanyAndProdCost(Company, Cost);
	}*/

	/*		@Override
			public List<Ecommerce> fetechProdCompanyAndProduct(String company, String product) {
				// TODO Auto-generated method stub
				return Repo.findByProdCompanyOrProdName(company, product);
			}*/
	
	
	/*@Override
	public List<Ecommerce> fetechProductCostMinAndMax(Double Mincost, Double Maxcost) {
		// TODO Auto-generated method stub
		return  Repo.findByProdCostBetween(Mincost, Maxcost);
	}*/
	
	/*@Override
	public List<Ecommerce> fetechProductNameILike(String prodname) {
		// TODO Auto-generated method stub
		return Repo.findByProdNameLike(prodname);
	}*/
	
	/*@Override
	public List<Ecommerce> fetechProdctNameAscOrderByCost(String prodname) {
		// TODO Auto-generated method stub
		return Repo.findByProdNameOrderByProdCostAsc(prodname);
	}*/
	
	
	/*
	@Override
	public long CountofCompany(String company) {
		// TODO Auto-generated method stub
		return Repo.countByProdCompany(company);
	}*/
	
	
	@Override
	public List<Ecommerce> fetechProductCostdetails(Double cost) {
		// TODO Auto-generated method stub
		return Repo.findByProdCostLessThan(cost);
	}
}
