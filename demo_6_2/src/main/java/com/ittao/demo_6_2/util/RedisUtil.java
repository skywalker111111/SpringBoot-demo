package com.ittao.demo_6_2.util;

import jakarta.annotation.Resource;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

@Component
public class RedisUtil {
    @Resource
    private RedisTemplate<String, Object> redisTemplate;

    /*** 通用操作 ***/

    public boolean expire(String key, long time){
        try{
            if(time>0){
                redisTemplate.expire(key,time, TimeUnit.SECONDS);
            }
            return true;
        } catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    public long getExpire(String key){
        return redisTemplate.getExpire(key,TimeUnit.SECONDS);
    }

    public boolean hasKey(String key){
        try{
            return redisTemplate.hasKey(key);
        } catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    public void del(String... keys){
        if(keys!=null && keys.length>0){
            if(keys.length==1){
                redisTemplate.delete(keys[0]);
            } else{
                redisTemplate.delete(CollectionUtils.arrayToList(keys).toString());
            }
        }
    }

    /*** String操作 ***/

    public Object get(String key){
        return key==null?null:redisTemplate.opsForValue().get(key);
    }

    public boolean set(String key, Object value){
        try{
            redisTemplate.opsForValue().set(key,value);
            return true;
        } catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    public boolean set(String key, Object value, long time){
        try{
            if(time>0){
                redisTemplate.opsForValue().set(key,value,time,TimeUnit.SECONDS);
            } else{
                set(key,value);
            }
            return true;
        } catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    public long incr(String key, long delta){
        if(delta<0){
            throw new RuntimeException("递增因子必须大于0");
        }
        return redisTemplate.opsForValue().increment(key,delta);
    }

    public long decr(String key, long delta){
        if(delta<0){
            throw new RuntimeException("递减因子必须大于0");
        }
        return redisTemplate.opsForValue().increment(key,-delta);
    }

    /*** Hash操作 ***/

    public Object hGet(String key, String item){
        return redisTemplate.opsForHash().get(key,item);
    }

    public Map<Object,Object> hmGet(String key){
        return redisTemplate.opsForHash().entries(key);
    }

    public boolean hmSet(String key, Map<String,Object> map){
        try{
            redisTemplate.opsForHash().putAll(key,map);
            return true;
        } catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    public boolean hmSet(String key, Map<String,Object> map, long time){
        try{
            redisTemplate.opsForHash().putAll(key,map);
            if(time>0){
                expire(key,time);
            }
            return true;
        } catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    public boolean hSet(String key, String item, Object value){
        try{
            redisTemplate.opsForHash().put(key,item,value);
            return true;
        } catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    public boolean hSet(String key, String item, Object value, long time){
        try{
            redisTemplate.opsForHash().put(key,item,value);
            if(time>0){
                expire(key,time);
            }
            return true;
        } catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    public void hDel(String key, Object... item){
        redisTemplate.opsForHash().delete(key,item);
    }

    public boolean hHasKey(String key, String item){
        return redisTemplate.opsForHash().hasKey(key,item);
    }

    public double hIncr(String key, String item, double by){
        return redisTemplate.opsForHash().increment(key,item,by);
    }

    public double hDecr(String key, String item, double by){
        return redisTemplate.opsForHash().increment(key,item,-by);
    }

    /*** Set操作 ***/

    public Set<Object> sMembers(String key){
        return redisTemplate.opsForSet().members(key);
    }

    public boolean sHasKey(String key, Object value){
        return redisTemplate.opsForSet().isMember(key,value);
    }

    public long sSet(String key, Object... values){
        try{
            return redisTemplate.opsForSet().add(key,values);
        } catch (Exception e){
            e.printStackTrace();
            return 0;
        }
    }

    public long sSet(String key, long time, Object... values){
        try{
            Long count = redisTemplate.opsForSet().add(key,values);
            if(time>0){
                expire(key,time);
            }
            return count;
        } catch (Exception e){
            e.printStackTrace();
            return 0;
        }
    }

    public long sGetSetSize(String key){
        try{
            return redisTemplate.opsForSet().size(key);
        } catch (Exception e){
            e.printStackTrace();
            return 0;
        }
    }

    public long setRemove(String key, Object... values){
        try{
            Long count = redisTemplate.opsForSet().remove(key,values);
            return count;
        } catch (Exception e){
            e.printStackTrace();
            return 0;
        }
    }

    /*** List操作 ***/

    public List<Object> lGet(String key, long start, long end){
        try{
            return redisTemplate.opsForList().range(key,start,end);
        } catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }

    public long lGetListSize(String key){
        try{
            return redisTemplate.opsForList().size(key);
        } catch (Exception e){
            e.printStackTrace();
            return 0;
        }
    }

    public Object lGetIndex(String key, long index){
        try{
            return redisTemplate.opsForList().index(key,index);
        } catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }

    public boolean lSet(String key, Object value){
        try{
            redisTemplate.opsForList().rightPush(key,value);
            return true;
        } catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    public boolean lSet(String key, Object value, long time){
        try{
            redisTemplate.opsForList().rightPush(key,value);
            if(time>0){
                expire(key,time);
            }
            return true;
        } catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    public boolean lSetAll(String key, List<Object> value){
        try{
            redisTemplate.opsForList().rightPushAll(key,value);
            return true;
        } catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    public boolean lSetAll(String key, List<Object> value, long time){
        try{
            redisTemplate.opsForList().rightPushAll(key,value);
            if(time>0){
                expire(key,time);
            }
            return true;
        } catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    public boolean lUpdateIndex(String key, long index, Object value){
        try{
            redisTemplate.opsForList().set(key,index,value);
            return true;
        } catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    public long lRemove(String key, long count, Object value){
        try{
            Long remove = redisTemplate.opsForList().remove(key,count,value);
            return remove;
        } catch (Exception e){
            e.printStackTrace();
            return 0;
        }
    }

    /*** ZSet操作 ***/

    public boolean zSet(String key, Object value, double score){
        try{
            redisTemplate.opsForZSet().add(key,value,score);
            return true;
        } catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    public boolean zSet(String key, Object value, double score, long time){
        try{
            Boolean result = redisTemplate.opsForZSet().add(key,value,score);
            if(time>0){
                expire(key,time);
            }
            return result;
        } catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    public Set<Object> zGet(String key, double min, double max){
        try{
            return redisTemplate.opsForZSet().rangeByScore(key,min,max);
        } catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }

    public long zRemove(String key, Object... values){
        try{
            Long count = redisTemplate.opsForZSet().remove(key,values);
            return count;
        } catch (Exception e){
            e.printStackTrace();
            return 0;
        }
    }

    /*** 原子操作 ***/

    public boolean setNx(String key, Object value){
        try{
            return Boolean.TRUE.equals(redisTemplate.opsForValue().setIfAbsent(key,value));
        } catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    public boolean setNx(String key, Object value, long time){
        try{
            Boolean result = redisTemplate.opsForValue().setIfAbsent(key,value,time,TimeUnit.SECONDS);
            return Boolean.TRUE.equals(result);
        } catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    public boolean setXx(String key, Object value){
        try{
            return Boolean.TRUE.equals(redisTemplate.opsForValue().setIfPresent(key,value));
        } catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    public boolean setXx(String key, Object value, long time){
        try{
            Boolean result = redisTemplate.opsForValue().setIfPresent(key,value,time,TimeUnit.SECONDS);
            return Boolean.TRUE.equals(result);
        } catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    public long incrByAtomic(String key, long delta){
        try{
            return redisTemplate.opsForValue().increment(key,delta);
        } catch (Exception e){
            e.printStackTrace();
            return 0;
        }
    }

    public double incrByFloat(String key, double delta){
        try{
            return redisTemplate.opsForValue().increment(key,delta);
        } catch (Exception e){
            e.printStackTrace();
            return 0;
        }
    }

    public boolean append(String key, String value){
        try{
            redisTemplate.opsForValue().append(key,value);
            return true;
        } catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }
}
