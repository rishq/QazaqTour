package com.alltrails.alltrails.ui.settings.advanced.opensource;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alltrails.infra.ui.compose.fragment.ComposeFragment;
import defpackage.b39;
import defpackage.f6s;
import defpackage.rk5;
import defpackage.sao;
import defpackage.szr;
import defpackage.w8o;
import defpackage.wce;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/alltrails/alltrails/ui/settings/advanced/opensource/OpenSourceAttributionFragment;", "Lcom/alltrails/infra/ui/compose/fragment/ComposeFragment;", "", "<init>", "()V", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class OpenSourceAttributionFragment extends ComposeFragment {
    @Override // com.alltrails.infra.ui.compose.fragment.ComposeFragment
    public final void Content(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1266574856);
        int i2 = (wceVar.h(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(2086551314, wceVar, new w8o(this)), wceVar, 3072, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new w8o(this, i);
        }
    }
}
