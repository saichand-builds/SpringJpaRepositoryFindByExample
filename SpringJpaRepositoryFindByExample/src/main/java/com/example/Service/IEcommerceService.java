package com.example.Service;

import java.util.List;

import org.springframework.data.domain.Sort.Direction;

import com.example.Model.Ecommerce;

public interface IEcommerceService {
	
	public List<Ecommerce> fetechProdCompany(String Company);
	
	public List<Ecommerce>fetechProdCompany(String Company,Double Cost);
	
	public List<Ecommerce> fetechProdCompanyAndProduct(String company, String product);
	
	public List<Ecommerce> fetechProductCostMinAndMax(Double Mincost, Double Maxcost);
	
	public List<Ecommerce>  fetechProductNameILike(String prodname);
	
	public List<Ecommerce> fetechProdctNameAscOrderByCost(String prodname);
	
	public long CountofCompany(String company);
	
	public List<Ecommerce> fetechProductCostdetails(Double cost);

}
