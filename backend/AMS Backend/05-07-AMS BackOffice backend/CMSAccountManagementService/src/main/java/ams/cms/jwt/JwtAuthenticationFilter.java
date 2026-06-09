package ams.cms.jwt;

import java.io.IOException;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.google.gson.JsonObject;

import io.jsonwebtoken.Claims;
import ams.cms.security.CustomUserDetailsService;
import ams.cms.security.SecurityUser;
import ams.cms.services.JwtTokenService;


@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter
{
	@Autowired
	private CustomUserDetailsService customUserDetailsService;
	
	@Autowired
	private JwtUtil jwtUtil;
	
	@Autowired
	private JwtTokenService jwtTokenService;
	
	public static String jwtTokenData;
	
	public static final String APPLICATION_JSON_VALUE="application/json";
	
	private static final String key = "76849f90acecd0ba54478ff1055f5d2f";
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException 
	{	
		try 
		{
			System.out.println("Inside doFilterInternal");
			String requestTokenHeader = request.getHeader("Authorization");
			String username = null;
			String jwtToken = null;
			  
					
				String requestUrl = getFullURL(request);
				if (requestUrl.indexOf("/actuator/health/") == -1) 
				{
					jwtUtil.setClaims(null);
				}
				
				if(requestTokenHeader != null && requestTokenHeader.startsWith("Bearer "))
				{
					String tokenValid = jwtTokenService.checkTokenValidation(requestTokenHeader);
					
					if (tokenValid.equals("Invalid") || tokenValid.equals("Session Expired") ) 
					{ 		
						response.setContentType(APPLICATION_JSON_VALUE);
						response.setStatus(455);
						
						JsonObject js = new JsonObject();
						js.addProperty("msg","Session Expired - Please Re-Login..");
						response.getWriter().write(js.toString());
						
						//Map<String, String> message = new HashMap<>();
						//message.put("message", "Session Timeout - Please Login");
						return;
					}
					else if(requestTokenHeader != null && requestTokenHeader.startsWith("Bearer ") && tokenValid.equals("Valid"))
					{
						if(requestTokenHeader.startsWith("Bearer ")) 
						{
							jwtToken = requestTokenHeader.substring(7);
						}
						else
						{
							jwtToken = requestTokenHeader;
						}
						
						if(jwtToken != null )
						{
							jwtTokenData = jwtToken;
							try 
							{
								username = this.jwtUtil.getUsernameFromToken(jwtToken);
							}
							catch (Exception ex) 
							{
								ex.printStackTrace();
								
								response.setContentType(APPLICATION_JSON_VALUE);
								response.setStatus(455);
								
								JsonObject js = new JsonObject();
								js.addProperty("msg","Session Expired - Please Re-Login..");
								response.getWriter().write(js.toString());
								
								//Map<String, String> message = new HashMap<>();
								//message.put("message", "Session Timeout - Please Login");
								return;
								
							}
							if (username != null && SecurityContextHolder.getContext().getAuthentication() == null)
							{
								SecurityUser securityUser = (SecurityUser) this.customUserDetailsService.getUserDetailsByUserName(username);

								Boolean isValid = false;
								if (securityUser != null) 
								{
									isValid = this.jwtUtil.validateTokenByJwtToken(jwtToken, securityUser);
								}
								
								if (isValid)
								{
									Claims claim = this.jwtUtil.getClaimsFromToken(jwtToken);					
									this.jwtUtil.setClaims(claim);
									
									UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(securityUser, null, securityUser.getAuthorities());
									usernamePasswordAuthenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
									SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
//									filterChain.doFilter(request, response);
								}
							}
						}	
					}
				}
			filterChain.doFilter(request, response);
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		
	}
	
	public static String getFullURL(HttpServletRequest request) 
	{
	    StringBuilder requestURL = new StringBuilder(request.getRequestURL().toString());
	    String queryString = request.getQueryString();

	    if (queryString == null) 
	    {
	        return requestURL.toString();
	    } else 
	    {
	        return requestURL.append('?').append(queryString).toString();
	    }
	}
	
}