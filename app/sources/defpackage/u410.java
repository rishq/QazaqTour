package defpackage;

import com.mapbox.maps.StylePropertyValueKind;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class u410 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[StylePropertyValueKind.values().length];
        try {
            iArr[StylePropertyValueKind.CONSTANT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[StylePropertyValueKind.TRANSITION.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[StylePropertyValueKind.EXPRESSION.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[StylePropertyValueKind.UNDEFINED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr;
    }
}
