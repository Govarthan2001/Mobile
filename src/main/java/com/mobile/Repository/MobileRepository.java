package com.mobile.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.mobile.entity.MobileEntity;

public interface MobileRepository extends JpaRepository<MobileEntity,Integer>  {
	@Query(value="select max(price) from mobiletable1",nativeQuery=true)
	Integer getmaxNq();
	
	@Query(value="select*from mobiletable1 where brand like 'n%'",nativeQuery=true)
	MobileEntity getgetstartWithr();
	
	@Query(value="select*from mobiletable1 where price =(select max(price) from mobiletable1)",nativeQuery=true)
	MobileEntity getmaxNqobj();
	
	@Query(value="select*from mobiletable1 where price between 25000 and 70000",nativeQuery=true)
	List<MobileEntity> getbetween();
	
	@Query(value="select*from mobiletable1 where brand = 'Samsung'",nativeQuery=true)
	MobileEntity getnameSamsung();
	
	@Query(value="select*from mobiletable1 where brand = ?1",nativeQuery=true)
	List<MobileEntity> getbrName(String a);
	
	@Query(value="select*from mobiletable1 where price = ?1",nativeQuery=true)
	List<MobileEntity> getwithPrice(Integer a);
	
	@Query(value="select*from mobiletable1 where price between ?1 and ?2",nativeQuery=true)
	List<MobileEntity> getBetweePrice(Integer a, Integer b);
	
	@Query(value="select*from mobiletable1 where price between ?1 and ?2",nativeQuery=true)
	List<MobileEntity> getBetweePriceRp(Integer a, Integer b);
	
	@Query(value="select e from MobileEntity e where e.brand = ?1")
	List<MobileEntity> getbrNamejpql(String a);
	
	@Query(value="select e.brand from MobileEntity e")
	List<String> getbrNameListjpql();
	
	@Query(value="select e from MobileEntity e where e.price  between  ?1 and ?2")
	List<MobileEntity> getBetweenPriceJpql(Integer a, Integer b);
    
	//@Query(value="select*from mobiletable1 where brand = ?1",nativeQuery=true)
	@Query(value="select e from MobileEntity e where e.brand = ?1")
	List<MobileEntity> getBrandNameExpgetBrandNameExp(String a);
	
	//@Query(value="select*from mobiletable1 where color = ?1",nativeQuery=true)
	@Query(value="select e from MobileEntity e where e.color = ?1")
	List<MobileEntity> getColorExp(String a);
	
}
