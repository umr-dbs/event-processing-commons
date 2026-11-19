package de.umr.event.impl;

import de.umr.event.Event;

public class SystemTimeEvent implements Event {

    private Object[] payload;
    private long t1;
    private long t2;
    private long startSystemTime;
    private long endSystemTime;

    public SystemTimeEvent(Object[] payload, long t1, long t2, long startSystemTime){
        this.payload = payload;
        this.t1 = t1;
        this.t2 = t2;
        this.startSystemTime = startSystemTime;
        this.endSystemTime = startSystemTime;
    }

    public SystemTimeEvent(Object[] payload, long t1, long t2, long startSystemTime, long endSystemTime){
        this.payload = payload;
        this.t1 = t1;
        this.t2 = t2;
        this.startSystemTime = startSystemTime;
        this.endSystemTime = endSystemTime;
    }

    @Override
    public Object get(int index) {
        return payload[index];
    }

    @Override
    public <T> T get(int index, Class<T> clazz) {
        return clazz.cast(payload[index]);
    }

    @Override
    public long getT1() {
        return t1;
    }

    @Override
    public long getT2() {
        return t2;
    }

    @Override
    public int getNumberOfAttributes() {
        return payload.length;
    }

    @Override
    public Event window(long t1, long t2) {
        return new SystemTimeEvent(payload,t1,t2, startSystemTime, endSystemTime);
    }

    @Override
    public long getStartingSystemTime(){
        return startSystemTime;
    }

    @Override
    public long getEndingSystemTime(){
        return endSystemTime;
    }

    @Override
    public void setSystemTime(long s){
        this.startSystemTime = s;
        this.endSystemTime = s;
    }

}
