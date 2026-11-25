package defpackage;

import android.content.Context;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.invalid.localmunity.service.feed.models.a;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class iew extends zjs {
    public final fne a;
    public final /* synthetic */ jew b;
    public final /* synthetic */ ldw c;
    public final /* synthetic */ ldw d;

    public iew(jew jewVar, ldw ldwVar, ldw ldwVar2) {
        this.b = jewVar;
        this.c = ldwVar;
        this.d = ldwVar2;
        Context context = jewVar.a;
        few fewVar = new few(this);
        w7f w7fVar = jewVar.e;
        this.a = new fne(context, fewVar, new gew(w7fVar), new hew(w7fVar));
    }

    @Override // defpackage.zjs
    public final void b(RecyclerView recyclerView, int i, int i2) {
        String string;
        qyi qyiVar = (qyi) this.c.invoke();
        Toolbar toolbar = this.b.b.y;
        String string2 = "";
        if (qyiVar instanceof kyi) {
            Object obj = ((kyi) qyiVar).a;
            if (obj instanceof a.b) {
                a.b bVar = (a.b) obj;
                boolean zBooleanValue = ((Boolean) this.d.invoke()).booleanValue();
                fne fneVar = this.a;
                Context context = fneVar.a;
                int iIntValue = ((Number) fneVar.c.invoke()).intValue();
                IntRange intRange = (IntRange) fneVar.b.invoke();
                int i3 = intRange.b;
                int i4 = intRange.c;
                boolean z = false;
                boolean z2 = false;
                if (i3 <= i4) {
                    while (true) {
                        if (i3 < iIntValue) {
                            ub3 ub3Var = (ub3) fneVar.d.invoke(Integer.valueOf(i3));
                            if (ub3Var != null) {
                                if (ub3Var instanceof ay10) {
                                    z = true;
                                } else if (ub3Var instanceof v15) {
                                    z2 = true;
                                }
                            }
                        }
                        if (i3 == i4) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
                if (!z) {
                    if (z2 || zBooleanValue) {
                        wq10 user = bVar.getFeedItemData().getUser();
                        if (user != null && (string = context.getString(R.string.post_title, user.getFirstName())) != null) {
                            string2 = string;
                        }
                    } else {
                        string2 = context.getString(R.string.comments);
                        string2.getClass();
                    }
                }
            }
        }
        toolbar.setTitle(string2);
    }
}
