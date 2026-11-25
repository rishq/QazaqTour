package defpackage;

import com.google.firebase.encoders.EncodingException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d9h implements fgn {
    public final /* synthetic */ byte a;

    public /* synthetic */ d9h(byte b) {
        this.a = b;
    }

    @Override // defpackage.raa
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                ggn ggnVar = (ggn) obj2;
                ggnVar.a(xnr.f, entry.getKey());
                ggnVar.a(xnr.g, entry.getValue());
                return;
            default:
                throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
