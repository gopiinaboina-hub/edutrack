package com.eduTrack.query;

public interface MasterDataMappingQuery {

	
	public String studentDetailsQuery="select * from  t_student  ";
	
	

	public String applicationSalesQuery="select * from  t_application ";
	
	
	public String commState="select state_id,state_name from  t_state ";
	

	public String commdistricts="select * from t_district wehre state_id=?1 ";
	
	
	
}
