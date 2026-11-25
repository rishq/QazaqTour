package defpackage;

import java.io.File;
import java.io.FileFilter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class kc9 implements FileFilter {
    public final /* synthetic */ byte a;

    public /* synthetic */ kc9(byte b) {
        this.a = b;
    }

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        switch (this.a) {
            case 0:
                if (!file.isFile()) {
                    return false;
                }
                if (!Intrinsics.f(file.getName(), "events.log")) {
                    String name = file.getName();
                    name.getClass();
                    if (!c.t(name, "events-", false)) {
                        return false;
                    }
                    String name2 = file.getName();
                    name2.getClass();
                    if (!c.m(name2, ".log", false)) {
                        return false;
                    }
                }
                return true;
            case 1:
                file.getClass();
                return byc.i(file).equals("json");
            case 2:
                file.getClass();
                return byc.i(file).equals("json");
            default:
                file.getClass();
                return byc.i(file).equals("json");
        }
    }
}
