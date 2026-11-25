package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public class jyh extends kyh implements bgh {
    public final String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jyh(String str, Function0 function0) {
        super(function0);
        str.getClass();
        this.c = str;
    }

    @Override // defpackage.bgh
    public final Object get(Object obj) {
        return ((bgh) s()).get(obj);
    }

    @Override // defpackage.bgh
    public final Object getDelegate(Object obj) {
        return ((bgh) s()).getDelegate(obj);
    }

    @Override // defpackage.dgh
    public final agh getGetter() {
        return ((bgh) s()).getGetter();
    }

    @Override // defpackage.aeh
    public final String getName() {
        return this.c;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((bgh) s()).invoke(obj);
    }
}
