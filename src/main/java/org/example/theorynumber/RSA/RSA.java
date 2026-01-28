package org.example.theorynumber.RSA;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RSA {
    private int p;
    private int q;
    private int n;
    private int fiN;
    private int e;
    private int d;
}