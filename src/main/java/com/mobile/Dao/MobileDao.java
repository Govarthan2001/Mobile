package com.mobile.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.mobile.Repository.MobileRepository;
import com.mobile.entity.MobileEntity;

@Repository
public class MobileDao {
@Autowired
MobileRepository mr;
	public String postvalue(List<MobileEntity>a) 
	{
		mr.saveAll(a);
		return "Save Successfilly";
	}
	public List<MobileEntity> getvalue() 
	{
		return mr.findAll();
	}
	public MobileEntity getIdValue(Integer id) 
	{	
		return mr.findById(id).orElse(null);
	}
	public String updateValue(MobileEntity m, Integer a) 
	{
	
		MobileEntity x = mr.findById(a).get();
		x.setBrand(m.getBrand());
		x.setPrice(m.getPrice());
		x.setColor(m.getColor());
		x.setSize(m.getSize());
		mr.save(x);
		return "Updated Successfully";
	}
	public String deletevalues(Integer a) 
	{
		
		mr.deleteById(a);
		return "Deleted Successfully";
	}
	public String updatePatch(MobileEntity m, Integer a) 
	{
		MobileEntity x = mr.findById(a).get();
		x.setPrice(m.getPrice());
		mr.save(x);
		return "Updated Successfully";
	}
	public String deleteallvalues() 
	{
		mr.deleteAll();
		return "Deleted Successfully";
	}
	public Integer getmaxNq() 
	{
		return mr.getmaxNq();
	}
	public MobileEntity getgetstartWithr() 
	{
		return mr.getgetstartWithr();
	}
	public MobileEntity getmaxNqobj() 
	{	
		return mr.getmaxNqobj();
	}
	public List<MobileEntity> getbetween() 
	{
		return mr.getbetween();
	}
	public MobileEntity getnameSamsung() 
	{
		return mr.getnameSamsung();
	}
	public List<MobileEntity> getbrName(String a) 
	{
		return mr.getbrName(a);
	}
	public List<MobileEntity> getwithPrice(Integer a) 
	{	
		return mr.getwithPrice(a);
	}
	public List<MobileEntity> getBetweePrice(Integer a, Integer b) 
	{	
		return mr.getBetweePrice(a,b);
	}
	public List<MobileEntity> getBetweePriceRp(Integer a, Integer b) 
	{
		return mr.getBetweePriceRp(a,b);
	}
	public List<MobileEntity> getbrNamejpql(String a) 
	{
		return mr.getbrNamejpql(a);
	}
	public List<String> getbrNameListjpql() 
	{
		return mr.getbrNameListjpql();
	}
	public List<MobileEntity> getBetweenPriceJpql(Integer a, Integer b) 
	{
		return mr.getBetweenPriceJpql(a,b);
	}
	public List<MobileEntity> getBrandNameExpgetBrandNameExp(String a) 
	{
		return mr.getBrandNameExpgetBrandNameExp(a);
	}
	public List<MobileEntity> getColorExp(String a) 
	{
		return mr.getColorExp(a);
	}


}
