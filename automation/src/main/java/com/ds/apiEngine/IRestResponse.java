package com.ds.apiEngine;

import io.restassured.response.Response;

public interface IRestResponse {

	public String getContent();

	public int getStatusCode();

	public boolean isSuccessful();

	public String getStatusDescription();

	public Response getResponse();

	public Exception getException();
}
