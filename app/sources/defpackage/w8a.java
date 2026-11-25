package defpackage;

import android.text.Editable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class w8a extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile w8a b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new tvw(cls, charSequence) : super.newEditable(charSequence);
    }
}
