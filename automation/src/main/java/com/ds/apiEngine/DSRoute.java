package com.ds.apiEngine;

import static com.ds.support.Constants.*;

public class DSRoute {

	public static String getAuthorizationTokenRoute() {
		return "/token";
	}

	public static String getAllSuppliersRoute() {
		return "v1/category/suppliers/all";
	}

	public static String getAllSuppliersInvalidRoute() {
		return "v1/category/suppliers";
	}

	public static String getSupplierByNameRoute() {
		return "v1/category/supplier/by-name";
	}

	public static String getSupplierByNameInvalidRoute() {
		return "v1/category";
	}

	public static String getSupplierByCategoryNameRoute() {
		return "v1/category/supplier-categories";
	}

	public static String getProductDetailsBySupplierNameandProdNoRoute() {
		return "v1/products/search/by-supplier-product";
	}

	public static String getProductDetailsBySkuRoute() {
		return "v1/products/search/by-product";
	}

	public static String getProductSpecificationsBySupplierItemRoute() {
		return "v1/products/search/specs";
	}

	public static String getProductPricesBySkuRoute() {
		return "v1/product/prices/search/by-product";
	}
	
	public static String getProductPricesBySkuSupplierRoute() {
		return "v1/product/prices/search/by-product-supplier";
	}
	
	public static String getBenchMarkDetailsByBenchMarkIdRoute() {
		return "v1/benchmark/search/by-benchmark-id";
	}
	
	public static String getBenchMarkDetailsByIncumbentSupplierNameRoute() {
		return "v1/benchmark/search/by-incumbent-supplier";
	}
	
	public static String getBenchMarkDetailsBySupplierNameMatchTypeRoute() {
		return "v1/benchmark/search/by-incumbent-supplier-matchtype";
	}
	public static String getBenchMarkDetailsByIncumbentSupplierNamePartNumberRoute() {
		return "v1/benchmark/search/by-incumbent-supplier-partnumber";
	}
	
	public static String getBenchMarkDetailsBySupplierNameRoute() {
		return "v1/benchmark/search/by-supplier-name";
	}
	
	public static String getBenchMarkDetailsByIncumbentSupplierNamePaSupplierNameRoute() {
		return "v1/benchmark/search/by-incumbent-supplier-pa-supplier";
	}

	public static String getProductDetailsByItemnumberandMatchtypeRoute() {
		return "v1/products/search/by-itemnumber-matchtype";
	}
	}
	
	
	
	
	

