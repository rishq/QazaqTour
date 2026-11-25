package com.qazaqtour.qazaqtour.map.util;

import android.content.Context;
import defpackage.bqs;
import defpackage.hm2;
import defpackage.j3o;
import defpackage.kf60;
import defpackage.ml6;
import defpackage.p28;
import defpackage.pe;
import defpackage.si3;
import defpackage.y;
import defpackage.zxm;
import kotlin.Metadata;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/qazaqtour/qazaqtour/map/util/QazaqTourGlideModule;", "Lkf60;", "<init>", "()V", "a", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class QazaqTourGlideModule extends kf60 {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bg\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Lcom/qazaqtour/qazaqtour/map/util/QazaqTourGlideModule$a;", "", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public interface a {
    }

    @Override // defpackage.kf60
    public final void O(Context context, com.bumptech.glide.a aVar, bqs bqsVar) {
        y.a("GlideModule", "GlideModule registerComponents activated");
        Object objD = ml6.D(a.class, context);
        objD.getClass();
        p28 p28Var = (p28) ((a) objD);
        bqsVar.j(new j3o((OkHttpClient) p28Var.m9.get()));
        si3.i = new pe(new zxm((hm2) p28Var.U2.get(), p28Var.W1()), (byte) 2);
    }
}
