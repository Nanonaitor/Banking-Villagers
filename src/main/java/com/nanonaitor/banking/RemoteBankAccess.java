package com.nanonaitor.banking;
import java.util.*;
import java.util.function.BooleanSupplier;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.*;
/** Optional server-side integration API. No dependency on the caller's mod. */
public final class RemoteBankAccess {
 private static final Map<UUID,Request> OPENING=new HashMap<>();
 private RemoteBankAccess(){}
 public static boolean open(EntityPlayerMP p,EntityVillager v,BooleanSupplier valid,Runnable close){
  if(!(v instanceof BankerEntity)||!v.isEntityAlive()||v.isChild()||valid==null||!valid.getAsBoolean())return false;
  Request r=new Request((BankerEntity)v,valid,close);OPENING.put(p.getUniqueID(),r);
  try{p.openGui(BankingVillagers.instance,2,p.world,0,0,0);return r.menu!=null&&p.openContainer==r.menu;}
  finally{OPENING.remove(p.getUniqueID());}
 }
 static BankMenu createMenu(EntityPlayer p){Request r=OPENING.get(p.getUniqueID());if(r==null||!r.valid.getAsBoolean())return null;return r.menu=new BankMenu(p.inventory,r.banker,r.valid,r.close);}
 private static final class Request{final BankerEntity banker;final BooleanSupplier valid;final Runnable close;BankMenu menu;Request(BankerEntity b,BooleanSupplier v,Runnable c){banker=b;valid=v;close=c;}}
}
