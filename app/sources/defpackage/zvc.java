package defpackage;

import io.ktor.util.cio.FileChannelsKt;
import java.io.File;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class zvc implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ v2y c;

    public /* synthetic */ zvc(v2y v2yVar, byte b) {
        this.b = b;
        this.c = v2yVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        v2y v2yVar = this.c;
        switch (b) {
            case 0:
                return FileChannelsKt.readChannel$lambda$2(v2yVar);
            default:
                File file = (File) v2yVar.getValue();
                file.mkdirs();
                return file;
        }
    }
}
