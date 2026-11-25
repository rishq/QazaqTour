package defpackage;

import io.ktor.util.cio.FileChannelsKt;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class x6a implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ File c;

    public /* synthetic */ x6a(File file, byte b) {
        this.b = b;
        this.c = file;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        File file = this.c;
        switch (b) {
            case 0:
                file.getClass();
                return file;
            case 1:
                file.getClass();
                return file;
            case 2:
                return FileChannelsKt.readChannel$lambda$0(file);
            case 3:
                synchronized (fxc.d) {
                    fxc.c.remove(file.getAbsolutePath());
                }
                return Unit.a;
            default:
                return Long.valueOf(file.length());
        }
    }
}
