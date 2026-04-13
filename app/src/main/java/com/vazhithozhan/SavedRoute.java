package com.vazhithozhan;

import java.io.Serializable;

public class SavedRoute implements Serializable {

    private String fromStop;
    private String toStop;
    private String busType; // "GOVERNMENT" or "PRIVATE"

    public SavedRoute(String fromStop, String toStop, String busType) {
        this.fromStop = fromStop;
        this.toStop   = toStop;
        this.busType  = busType;
    }

    public String getFromStop() { return fromStop; }
    public String getToStop()   { return toStop; }
    public String getBusType()  { return busType; }

    public void setFromStop(String fromStop) { this.fromStop = fromStop; }
    public void setToStop(String toStop)     { this.toStop = toStop; }
    public void setBusType(String busType)   { this.busType = busType; }
}
