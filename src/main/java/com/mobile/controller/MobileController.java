package com.mobile.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.GlobalExceptionHandler.ColourNotFoundException;
import com.GlobalExceptionHandler.NameNotFoundException;
import com.mobile.entity.MobileEntity;
import com.mobile.service.MobileService;

import java.util.*;

@RestController
@RequestMapping(value="/mob/api")
public class MobileController {
	@Autowired
	MobileService ms;
	@PostMapping(value="/postAll")
	public String postValue(@RequestBody List<MobileEntity>a) {
		return ms.postValue(a);
	}
	
	@GetMapping(value="/getAll")
	public List<MobileEntity> getValue() {
		return ms.getValue();
	}
	
	@GetMapping(value="/getbyId/{id}")
	public MobileEntity getbyId(@PathVariable Integer id) {
		return ms.getIdValue(id);
	}
	
	@PutMapping(value = "/update/{a}")
	public String updateValue(@RequestBody MobileEntity m,@PathVariable Integer a)
	{
		return ms.updatevalue(m,a);
	}
	@DeleteMapping(value ="/delete/{a}")
	public String deleteValues(@PathVariable Integer a)
	{
		return ms.deletevalues(a);
	}
	@PatchMapping(value = "/updatepatch/{a}")
	public String updatePatch(@RequestBody MobileEntity m,@PathVariable Integer a)
	{
		return ms.updatePatch(m,a);
	}
	
	@DeleteMapping(value ="/deleteall")
	public String deleteallValues()
	{
		return ms.deleteallvalues();
	}
	
	@GetMapping(value ="/getMaxPrice")
	public Integer getmaxPrice()
	{
		return ms.getmaxPrice();
	}
	@GetMapping(value ="/getMaxPriceObj")
	public MobileEntity getmaxPriceobj()
	{
		return ms.getmaxPriceobj();
	}
	@GetMapping(value ="/getSortedList")
	public List<MobileEntity> getSortedList()
	{
		return ms.getSortedList();
	}
	
	@GetMapping(value ="/getColorCount")
	public Long colorCount()
	{
		return ms.colorCount();
	}
	
	@GetMapping(value ="/getmaxNq")
	public Integer getmaxNq()
	{
		return ms.getmaxNq();
	}
	@GetMapping(value ="/getmaxNqObj")
	public MobileEntity getmaxNqobj()
	{
		return ms.getmaxNqobj();
	}
	
	@GetMapping(value ="/getstartWithr")
	public MobileEntity getgetstartWithr()
	{
		return ms.getgetstartWithr();
	}
	
	@GetMapping(value ="/getbetween")
	public List<MobileEntity> getbetween()
	{
		return ms.getbetween();
	}
	
	@GetMapping(value ="/getnameSamsung")
	public MobileEntity getnameSamsung()
	{
		return ms.getnameSamsung();
	}
	
	@GetMapping(value ="/getbrName/{a}")
	public List<MobileEntity> getbrName(@PathVariable String a)
	{
		return ms.getbrName(a);
	}
	
	@GetMapping(value ="/getwithPrice/{a}")
	public List<MobileEntity> getwithPrice(@PathVariable Integer a)
	{
		return ms.getwithPrice(a);
	}
	
	@GetMapping(value ="/getBetweePrice/{a}/{b}")
	public List<MobileEntity> getBetweePrice(@PathVariable Integer a,@PathVariable Integer b)
	{
		return ms.getBetweePrice(a,b);
	}
	
	@GetMapping(value ="/getBetweePriceRp")
	public List<MobileEntity> getBetweePriceRp(@RequestParam Integer a,@RequestParam Integer b)
	{
		return ms.getBetweePriceRp(a,b);
	}
	@GetMapping(value ="/getbrNamejpql/{a}")
	public List<MobileEntity> getbrNamejpql(@PathVariable String a)
	{
		return ms.getbrNamejpql(a);
	}
	@GetMapping(value ="/getbrNameListjpql")
	public List<String>getbrNameListjpql()
	{
		return ms.getbrNameListjpql();
	}
	@GetMapping(value = "/getBetweenPriceJpql/{a}/{b}")
	public List<MobileEntity> getBetweenPriceJpql(@PathVariable Integer a,@PathVariable Integer b)
	{
		return ms.getBetweenPriceJpql(a,b);
	}
	
	
	@GetMapping(value = "/getBrandNameExp/{a}")
	public List<MobileEntity> getBrandNameExpgetBrandNameExp(@PathVariable String a) throws NameNotFoundException
	{
		return ms.getBrandNameExpgetBrandNameExp(a);
	}
	
	@GetMapping(value = "/getColoExp/{a}")
	public List<MobileEntity> getColorExp(@PathVariable String a) throws ColourNotFoundException
	{
		return ms.getColorExp(a);
	}
	
}
