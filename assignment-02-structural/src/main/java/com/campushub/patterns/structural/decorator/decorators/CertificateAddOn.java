package com.campushub.patterns.structural.decorator.decorators;

import com.campushub.domain.AddOn;
import com.campushub.dto.BookingContracts;
import com.campushub.patterns.structural.decorator.BookingPrice;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class CertificateAddOn implements BookingPrice {
    private final BookingPrice base;

    public CertificateAddOn(BookingPrice base) {
        this.base = base;
    }

    @Override
    public BigDecimal total() {
        return base.total().add(new BigDecimal("5.00"));
    }

    @Override
    public List<BookingContracts.PriceLine> addons() {
        var addons = new ArrayList<>(base.addons());
        addons.add(new BookingContracts.PriceLine(AddOn.CERTIFICATE.label(), new BigDecimal("5.00")));

        return addons.stream().toList();
    }
}
