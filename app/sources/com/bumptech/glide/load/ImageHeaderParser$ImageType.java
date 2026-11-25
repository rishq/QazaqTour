package com.bumptech.glide.load;

import defpackage.pbg;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public enum ImageHeaderParser$ImageType {
    GIF(true),
    JPEG(false),
    RAW(false),
    PNG_A(true),
    PNG(false),
    WEBP_A(true),
    WEBP(false),
    ANIMATED_WEBP(true),
    AVIF(true),
    ANIMATED_AVIF(true),
    UNKNOWN(false);

    public final boolean b;

    ImageHeaderParser$ImageType(boolean z) {
        this.b = z;
    }

    public boolean hasAlpha() {
        return this.b;
    }

    public boolean isWebp() {
        int i = pbg.a[ordinal()];
        return i == 1 || i == 2 || i == 3;
    }
}
