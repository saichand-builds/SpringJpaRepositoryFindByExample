package com.example.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Model.Ecommerce;

public interface IEcommerceRepo  extends JpaRepository<Ecommerce, Integer>{
	
	// select batchId,prodCompany,prodCost,prodCompany 
	//from Ecommerce 
	// where ProdCompany=?
	//public List<Ecommerce> findByProdCompany(String Company);
		
	public List<Ecommerce>findByProdCompanyEquals(String  company);
	
	public List<Ecommerce>findByProdCompanyIgnoreCase(String company);
	
	public List<Ecommerce> findByProdCompanyAndProdCost(String company, Double cost);
	
	public List<Ecommerce> findByProdCompanyOrProdName(String company, String productname);
	
	public List<Ecommerce> findByProdCostBetween(Double mincost, Double maxcost);
	
	public List<Ecommerce> findByProdNameLike(String prodname);

	public List<Ecommerce> findByProdNameOrderByProdCostAsc(String prodname);

	public  long countByProdCompany(String prodname);	
	
	public List<Ecommerce> findByProdCostLessThan(double cost);
}
