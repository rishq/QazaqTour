package defpackage;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public enum k600 {
    Easy(new IntRange(1, 2, 1)),
    Moderate(new IntRange(3, 4, 1)),
    Hard(new IntRange(5, 6, 1)),
    Strenuous(new IntRange(7, 9, 1));

    private final IntRange range;
    private static final /* synthetic */ wra $ENTRIES = ln1.O(values());
    public static final a Companion = new a(null);

    k600(IntRange intRange) {
        this.range = intRange;
    }

    public static wra getEntries() {
        return $ENTRIES;
    }

    public final int getFirstValueInRange() {
        return this.range.b;
    }

    public final IntRange getRange() {
        return this.range;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final k600 parseFromRating(int i) {
            k600 k600Var = k600.Easy;
            IntRange range = k600Var.getRange();
            int i2 = range.b;
            if (i <= range.c && i2 <= i) {
                return k600Var;
            }
            k600 k600Var2 = k600.Moderate;
            IntRange range2 = k600Var2.getRange();
            int i3 = range2.b;
            if (i <= range2.c && i3 <= i) {
                return k600Var2;
            }
            k600 k600Var3 = k600.Hard;
            IntRange range3 = k600Var3.getRange();
            int i4 = range3.b;
            if (i <= range3.c && i4 <= i) {
                return k600Var3;
            }
            k600 k600Var4 = k600.Strenuous;
            IntRange range4 = k600Var4.getRange();
            return (i > range4.c || range4.b > i) ? k600Var3 : k600Var4;
        }

        private a() {
        }
    }
}
