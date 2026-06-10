package com.piggy.bank.model;

import io.swagger.v3.oas.annotations.media.Schema;

/** Aggregated statistics for transactions. */
public class Estatistica {
  @Schema(description = "Number of transactions in the last 60 seconds", example = "5")
  private long count;

  @Schema(description = "Total sum of transaction values", example = "543.21")
  private double sum;

  @Schema(description = "Average transaction value", example = "108.64")
  private double avg;

  @Schema(description = "Minimum transaction value", example = "10.00")
  private double min;

  @Schema(description = "Maximum transaction value", example = "200.00")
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
