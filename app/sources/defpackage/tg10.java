package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.nio.channels.FileChannel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class tg10 implements wg10, v040 {
    public final /* synthetic */ File b;

    @Override // defpackage.v040
    public File b() {
        return this.b;
    }

    @Override // defpackage.wg10
    public FileChannel getChannel() {
        return new FileInputStream(this.b).getChannel();
    }
}
