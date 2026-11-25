package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public enum rhj {
    NATIVE_WITH_FALLBACK(true, true, true, false, true, true, true),
    NATIVE_ONLY(true, true, false, false, false, true, true),
    KATANA_ONLY(false, true, false, false, false, false, false),
    WEB_ONLY(false, false, true, false, true, false, false),
    WEB_VIEW_ONLY(false, false, true, false, false, false, false),
    DIALOG_ONLY(false, true, true, false, true, true, true),
    DEVICE_AUTH(false, false, false, true, false, false, false);

    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    rhj(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = z4;
        this.f = z5;
        this.g = z6;
        this.h = z7;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static rhj[] valuesCustom() {
        return (rhj[]) Arrays.copyOf(values(), 7);
    }

    public final boolean allowsCustomTabAuth() {
        return this.f;
    }

    public final boolean allowsDeviceAuth() {
        return this.e;
    }

    public final boolean allowsFacebookLiteAuth() {
        return this.g;
    }

    public final boolean allowsGetTokenAuth() {
        return this.b;
    }

    public final boolean allowsInstagramAppAuth() {
        return this.h;
    }

    public final boolean allowsKatanaAuth() {
        return this.c;
    }

    public final boolean allowsWebViewAuth() {
        return this.d;
    }
}
