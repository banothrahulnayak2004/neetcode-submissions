class TimeMap {
Map<String,List<Integer>> tmap;
Map<String,List<String>> vmap;
public TimeMap(){
tmap=new HashMap<>();
vmap=new HashMap<>();
}
public void set(String key,String value,int timestamp){
tmap.putIfAbsent(key,new ArrayList<>());
vmap.putIfAbsent(key,new ArrayList<>());
tmap.get(key).add(timestamp);
vmap.get(key).add(value);
}
public String get(String key,int timestamp){
if(!tmap.containsKey(key)) return "";
List<Integer> list=tmap.get(key);
int l=0,r=list.size()-1,ans=-1;
while(l<=r){
int m=l+(r-l)/2;
if(list.get(m)<=timestamp){
ans=m;
l=m+1;
}else r=m-1;
}
return ans==-1?"":vmap.get(key).get(ans);
}
}