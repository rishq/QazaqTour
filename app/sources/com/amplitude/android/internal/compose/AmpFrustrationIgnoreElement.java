package com.amplitude.android.internal.compose;

import defpackage.log;
import defpackage.ma0;
import defpackage.n7l;
import defpackage.v52;
import defpackage.w7l;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/amplitude/android/internal/compose/AmpFrustrationIgnoreElement;", "Lw7l;", "Lma0;", "android"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class AmpFrustrationIgnoreElement extends w7l {
    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof AmpFrustrationIgnoreElement);
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (Boolean.hashCode(false) * 31);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        return new ma0();
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.a = "ampIgnoreFrustrationAnalytics";
        v52 v52Var = logVar.c;
        Boolean bool = Boolean.FALSE;
        v52Var.c(bool, "ignoreRageClick");
        v52Var.c(bool, "ignoreDeadClick");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        ((ma0) n7lVar).getClass();
    }

    public final String toString() {
        return "AmpFrustrationIgnoreElement(ignoreRageClick=false, ignoreDeadClick=false)";
    }
}
