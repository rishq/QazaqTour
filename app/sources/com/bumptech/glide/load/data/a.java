package com.bumptech.glide.load.data;

import android.os.ParcelFileDescriptor;
import defpackage.x88;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements x88 {
    public final ParcelFileDescriptorRewinder$InternalRewinder b;

    public a(ParcelFileDescriptor parcelFileDescriptor) {
        this.b = new ParcelFileDescriptorRewinder$InternalRewinder(parcelFileDescriptor);
    }

    @Override // defpackage.x88
    public final Object a() {
        return this.b.rewind();
    }

    public final ParcelFileDescriptor b() {
        return this.b.rewind();
    }

    @Override // defpackage.x88
    public final void c() {
    }
}
