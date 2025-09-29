package com.mobile.service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.GlobalExceptionHandler.ColourNotFoundException;
import com.GlobalExceptionHandler.NameNotFoundException;
import com.mobile.Dao.MobileDao;
import com.mobile.entity.MobileEntity;

@Service
public class MobileService {
@Autowired
MobileDao md;
public String postValue(List<MobileEntity> a)
{
	return md.postvalue(a);
}
public List<MobileEntity> getValue() {
	return md.getvalue();
}
public MobileEntity getIdValue(Integer id) {

	return md.getIdValue(id);
}
public String updatevalue(MobileEntity m, Integer a) {

	return md.updateValue(m,a);
}
public String deletevalues(Integer a) {

	return md.deletevalues(a);
}
public String updatePatch(MobileEntity m, Integer a) {

	return md.updatePatch(m,a);
}
public String deleteallvalues() {

	return md.deleteallvalues();
}
public Integer getmaxPrice() {
	List<MobileEntity> x = md.getvalue();
	return x.stream().map(y->y.getPrice()).max(Comparable::compareTo).get();
}
public MobileEntity getmaxPriceobj() {
	
	List<MobileEntity> x = md.getvalue();
	return x.stream().max(Comparator.comparing(MobileEntity::getPrice)).get();
}
public List<MobileEntity> getSortedList() {
	List<MobileEntity> x = md.getvalue();
	return x.stream().sorted(Comparator.comparing(MobileEntity::getBrand)).collect(Collectors.toList());
}

public Long colorCount() {
	List<MobileEntity> x = md.getvalue();
	return x.stream().map(y->y.getColor()).count();
}
public Integer getmaxNq() {

	return md.getmaxNq();
}
public MobileEntity getgetstartWithr() {

	return md.getgetstartWithr();
}
public MobileEntity getmaxNqobj() {

	return md.getmaxNqobj();
}
public List<MobileEntity> getbetween() {

	return md.getbetween();
}
public MobileEntity getnameSamsung() {

	return md.getnameSamsung();
}
public List<MobileEntity> getbrName(String a) {

	return md.getbrName(a);
}
public List<MobileEntity> getwithPrice(Integer a) {

	return md.getwithPrice(a);
}
public List<MobileEntity> getBetweePrice(Integer a, Integer b) {

	return md.getBetweePrice(a,b);
}
public List<MobileEntity> getBetweePriceRp(Integer a, Integer b) {

	return md.getBetweePriceRp(a,b);
}
public List<MobileEntity> getbrNamejpql(String a) {

	return md.getbrNamejpql(a);
}
public List<String> getbrNameListjpql() {

	return md.getbrNameListjpql();
}
public List<MobileEntity> getBetweenPriceJpql(Integer a, Integer b) {

	return md.getBetweenPriceJpql(a,b);
}
public List<MobileEntity> getBrandNameExpgetBrandNameExp(String a) throws NameNotFoundException {
	List<MobileEntity> result = md.getBrandNameExpgetBrandNameExp(a);
	if(result.isEmpty()) 
	{
		throw new NameNotFoundException("Not Found");
	}
	else
	{
		return md.getBrandNameExpgetBrandNameExp(a);
	}
}
public List<MobileEntity> getColorExp(String a) throws ColourNotFoundException {
	List<MobileEntity> result = md.getColorExp(a);
	if(result.isEmpty())
	{
		throw new ColourNotFoundException("Not Found");
	}
	else {
		return md.getColorExp(a);
	}
}






}
