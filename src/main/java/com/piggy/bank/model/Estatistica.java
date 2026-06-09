package com.piggy.bank.model;

/** Aggregated statistics for transactions. */
public class Estatistica {
  private long count;
  private double sum;
  private double avg;
  private double min;
  private double max;

  /**
   * Constructs a new Estatistica with the given aggregated values.
   *
   * @param count the number of transactions
   * @param sum the total sum of transaction values
   * @param avg the average transaction value
   * @param min the minimum transaction value
   * @param max the maximum transaction value
   */
  public Estatistica(long count, double sum, double avg, double min, double max) {
    this.count = count;
    this.sum = sum;
    this.avg = avg;
    this.min = min;
    this.max = max;
  }

  public long getCount() {
    return count;
  }

  public double getSum() {
    return sum;
  }

  public double getAvg() {
    return avg;
  }

  public double getMin() {
    return min;
  }

  public double getMax() {
    return max;
  }
}
