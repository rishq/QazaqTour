package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public class iyh extends kyh implements zfh {
    public final String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iyh(String str, Function0 function0) {
        super(function0);
        str.getClass();
        this.c = str;
    }

    @Override // defpackage.zfh
    public final Object getDelegate() {
        return ((zfh) s()).getDelegate();
    }

    @Override // defpackage.dgh
    public final yfh getGetter() {
        return ((zfh) s()).getGetter();
    }

    @Override // defpackage.aeh
    public final String getName() {
        return this.c;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return ((zfh) s()).invoke();
    }
}
