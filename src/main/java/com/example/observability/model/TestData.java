package com.example.observability.model;

public class TestData {

  private String dataPoint1;
  private int dataPoint2;
  private boolean dataPoint3;

  public TestData(String dataPoint1, int dataPoint2, boolean dataPoint3) {
    this.dataPoint1 = dataPoint1;
    this.dataPoint2 = dataPoint2;
    this.dataPoint3 = dataPoint3;
  }

  public String getDataPoint1() {
    return dataPoint1;
  }

  public void setDataPoint1(String dataPoint1) {
    this.dataPoint1 = dataPoint1;
  }

  public int getDataPoint2() {
    return dataPoint2;
  }

  public void setDataPoint2(int dataPoint2) {
    this.dataPoint2 = dataPoint2;
  }

  public boolean isDataPoint3() {
    return dataPoint3;
  }

  public void setDataPoint3(boolean dataPoint3) {
    this.dataPoint3 = dataPoint3;
  }

  @Override
  public String toString() {
    return "TestData [dataPoint1=" + dataPoint1 + ", dataPoint2=" + dataPoint2 + ", dataPoint3="
        + dataPoint3 + "]";
  }


}
