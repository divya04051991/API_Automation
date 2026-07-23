package com.ds.Endpoints;

	import com.ds.Endpoints.AuthorizationEndpoint;
	import io.restassured.response.Response;
	import java.util.HashMap;

	public class TokenManager {

	    private static String token;
	    private static long tokenGeneratedTime;
	    private static final long TOKEN_VALIDITY_DURATION = 1000 * 60 * 10; // 10 minutes

	    public static String getToken(String appName, String username, String password) {
	        // Return existing token if still valid
	        if (token != null && (System.currentTimeMillis() - tokenGeneratedTime) < TOKEN_VALIDITY_DURATION) {
	            return token;
	        }

	        // Otherwise, generate a new token
	        Response response = AuthorizationEndpoint.generateToken(appName, username, password);
	        HashMap<String, String> tokenData = AuthorizationEndpoint.extractTokenData(response);

	        token = tokenData.get("token");
	        tokenGeneratedTime = System.currentTimeMillis();

	        return token;
	    }
	}


