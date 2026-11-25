package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.Iterator;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class xt9 implements Sequence, du9 {
    public final /* synthetic */ byte a;
    public final Sequence b;
    public final int c;

    public xt9(Sequence sequence, int i, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = sequence;
                this.c = i;
                if (i >= 0) {
                    return;
                }
                wg3.l(d6e.k("count must be non-negative, but was ", i, CoreConstants.DOT));
                throw null;
            default:
                sequence.getClass();
                this.b = sequence;
                this.c = i;
                if (i >= 0) {
                    return;
                }
                wg3.l(d6e.k("count must be non-negative, but was ", i, CoreConstants.DOT));
                throw null;
        }
    }

    @Override // defpackage.du9
    public final Sequence a(int i) {
        byte b = this.a;
        Sequence sequence = this.b;
        int i2 = this.c;
        switch (b) {
            case 0:
                int i3 = i2 + i;
                return i3 < 0 ? new xt9(this, i, (byte) 0) : new xt9(sequence, i3, (byte) 0);
            default:
                return i >= i2 ? iaa.a : new ugx(sequence, i, i2);
        }
    }

    @Override // defpackage.du9
    public final Sequence b(int i) {
        byte b = this.a;
        Sequence sequence = this.b;
        int i2 = this.c;
        switch (b) {
            case 0:
                int i3 = i2 + i;
                return i3 < 0 ? new xt9(this, i, (byte) 1) : new ugx(sequence, i2, i3);
            default:
                return i >= i2 ? this : new xt9(sequence, i, (byte) 1);
        }
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return new wt9(this);
            default:
                return new wt9(this, (byte) 0);
        }
    }
}
