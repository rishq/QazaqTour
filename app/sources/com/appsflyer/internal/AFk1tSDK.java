package com.appsflyer.internal;

import defpackage.k530;
import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class AFk1tSDK extends FilterInputStream {
    private long[] AFAdRevenueData;
    private byte[] areAllFieldsValid;
    private int component1;
    private short component2;
    private int component3;
    private long[] component4;
    private int getCurrencyIso4217Code;
    private final int getMediationNetwork;
    private final int getMonetizationNetwork;
    private final int getRevenue;
    private int hashCode;

    private AFk1tSDK(InputStream inputStream, int i, int i2, short s, int i3, int i4, byte b) throws IOException {
        super(new BufferedInputStream(inputStream, 4096));
        this.getCurrencyIso4217Code = 1;
        this.component1 = Integer.MAX_VALUE;
        int iMin = Math.min(Math.max((int) s, 4), 8);
        this.getMonetizationNetwork = iMin;
        this.areAllFieldsValid = new byte[iMin];
        this.AFAdRevenueData = new long[4];
        this.component4 = new long[4];
        this.component3 = iMin;
        this.hashCode = iMin;
        this.AFAdRevenueData = AFk1sSDK.getCurrencyIso4217Code(i ^ i4, iMin ^ i4);
        this.component4 = AFk1sSDK.getCurrencyIso4217Code(i2 ^ i4, i3 ^ i4);
        this.getRevenue = 100;
        this.getMediationNetwork = 100;
    }

    private int AFAdRevenueData() throws IOException {
        int i = this.component1;
        if (i == Integer.MAX_VALUE) {
            i = ((FilterInputStream) this).in.read();
            this.component1 = i;
        }
        if (this.component3 == this.getMonetizationNetwork) {
            this.areAllFieldsValid[0] = (byte) i;
            if (i < 0) {
                k530.f("unexpected block size");
                return 0;
            }
            int i2 = 1;
            do {
                int i3 = ((FilterInputStream) this).in.read(this.areAllFieldsValid, i2, this.getMonetizationNetwork - i2);
                if (i3 <= 0) {
                    break;
                }
                i2 += i3;
            } while (i2 < this.getMonetizationNetwork);
            if (i2 < this.getMonetizationNetwork) {
                k530.f("unexpected block size");
                return 0;
            }
            int i4 = this.getRevenue;
            if (i4 == this.getMediationNetwork) {
                getMonetizationNetwork();
            } else {
                if (this.getCurrencyIso4217Code <= i4) {
                    getMonetizationNetwork();
                }
                int i5 = this.getCurrencyIso4217Code;
                if (i5 < this.getMediationNetwork) {
                    this.getCurrencyIso4217Code = i5 + 1;
                } else {
                    this.getCurrencyIso4217Code = 1;
                }
            }
            int i6 = ((FilterInputStream) this).in.read();
            this.component1 = i6;
            this.component3 = 0;
            int i7 = this.getMonetizationNetwork;
            if (i6 < 0) {
                i7 -= this.areAllFieldsValid[i7 - 1] & 255;
            }
            this.hashCode = i7;
        }
        return this.hashCode;
    }

    private void getMonetizationNetwork() {
        long[] jArr = this.AFAdRevenueData;
        long[] jArr2 = this.component4;
        short s = this.component2;
        long j = jArr[s % 4] * 2147483085;
        long j2 = jArr2[(s + 2) % 4];
        int i = (s + 3) % 4;
        jArr2[i] = ((jArr[i] * 2147483085) + j2) / 2147483647L;
        jArr[i] = (j + j2) % 2147483647L;
        for (int i2 = 0; i2 < this.getMonetizationNetwork; i2++) {
            byte[] bArr = this.areAllFieldsValid;
            bArr[i2] = (byte) (((long) bArr[i2]) ^ ((this.AFAdRevenueData[this.component2] >> (i2 << 3)) & 255));
        }
        this.component2 = (short) ((this.component2 + 1) % 4);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() throws IOException {
        AFAdRevenueData();
        return this.hashCode - this.component3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            AFAdRevenueData();
            int i5 = this.component3;
            if (i5 >= this.hashCode) {
                if (i4 == i) {
                    return -1;
                }
                return i2 - (i3 - i4);
            }
            byte[] bArr2 = this.areAllFieldsValid;
            this.component3 = i5 + 1;
            bArr[i4] = bArr2[i5];
        }
        return i2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) throws IOException {
        long j2 = 0;
        while (j2 < j && read() != -1) {
            j2++;
        }
        return j2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        AFAdRevenueData();
        int i = this.component3;
        if (i >= this.hashCode) {
            return -1;
        }
        byte[] bArr = this.areAllFieldsValid;
        this.component3 = i + 1;
        return bArr[i] & 255;
    }

    public AFk1tSDK(InputStream inputStream, int i, int i2, short s, int i3, int i4) throws IOException {
        this(inputStream, i, i2, s, i3, i4, (byte) 0);
    }
}
