package defpackage;

import java.io.File;
import java.io.FilenameFilter;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class xya implements FilenameFilter {
    public final /* synthetic */ dza a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ xya(dza dzaVar, Function1 function1) {
        this.a = dzaVar;
        this.b = function1;
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        return str != null && StringsKt.L(str, this.a.b, false) && ((Boolean) this.b.invoke(str)).booleanValue();
    }
}
