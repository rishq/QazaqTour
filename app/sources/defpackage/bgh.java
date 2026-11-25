package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public interface bgh extends dgh, Function1 {
    Object get(Object obj);

    Object getDelegate(Object obj);

    @Override // defpackage.dgh
    agh getGetter();
}
