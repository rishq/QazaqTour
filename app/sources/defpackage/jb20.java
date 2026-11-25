package defpackage;

import android.util.JsonToken;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class jb20 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[JsonToken.values().length];
        a = iArr;
        iArr[JsonToken.NUMBER.ordinal()] = 1;
        iArr[JsonToken.BOOLEAN.ordinal()] = 2;
        iArr[JsonToken.STRING.ordinal()] = 3;
    }
}
