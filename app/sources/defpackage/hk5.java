package defpackage;

import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.extension.style.types.PromoteId;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class hk5 implements Expected.Transformer {
    public final /* synthetic */ byte b;
    public final /* synthetic */ PromoteId c;

    public /* synthetic */ hk5(PromoteId promoteId, byte b) {
        this.b = b;
        this.c = promoteId;
    }

    @Override // com.mapbox.bindgen.Expected.Transformer
    public final Object invoke(Object obj) {
        byte b = this.b;
        PromoteId promoteId = this.c;
        String str = (String) obj;
        switch (b) {
            case 0:
                str.getClass();
                return Value.valueOf(promoteId.getPropertyName());
            default:
                return PromoteId.toValue$lambda$0(promoteId, str);
        }
    }
}
