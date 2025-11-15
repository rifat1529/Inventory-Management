package com.ecommerce.report;

import com.ecommerce.model.Order;

import java.util.List;

public interface ReportExporter {
    void export(Report report,List<Order> orders, String filePath) throws Exception;
}
