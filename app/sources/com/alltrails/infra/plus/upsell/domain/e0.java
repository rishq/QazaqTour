package com.alltrails.infra.plus.upsell.domain;

import defpackage.nnx;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class e0 {
    public static final nnx a(UpsellTrigger upsellTrigger) {
        upsellTrigger.getClass();
        if (upsellTrigger instanceof UpsellTrigger.GenericWithParams.TierPreSelect) {
            return ((UpsellTrigger.GenericWithParams.TierPreSelect) upsellTrigger).getB();
        }
        return null;
    }
}
