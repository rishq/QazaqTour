package bo.p000app;

import com.braze.support.BrazeLogger;
import defpackage.jz4;
import defpackage.unh;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\b\u001a\u00028\u0000\"\u0010\b\u0000\u0010\u0003*\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0007J:\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u000e\b\u0000\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\fH\u0007¨\u0006\u0010"}, d2 = {"Lbo/app/v0;", "", "", "TargetEnum", "", "enumValue", "Ljava/lang/Class;", "targetEnumClass", "a", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Enum;", "Ljava/util/EnumSet;", "sourceEnumSet", "", "sourceStringSet", "<init>", "()V", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
public final class v0 {
    public static final v0 a = new v0();

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "TargetEnum", "", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class a extends unh implements Function0<String> {
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(0);
            this.b = str;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Failed to create valid enum from string: " + this.b;
        }
    }

    private v0() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <TargetEnum extends Enum<TargetEnum>> EnumSet<TargetEnum> a(Class<TargetEnum> targetEnumClass, Set<String> sourceStringSet) {
        targetEnumClass.getClass();
        sourceStringSet.getClass();
        EnumSet<TargetEnum> enumSet = (EnumSet<TargetEnum>) EnumSet.noneOf(targetEnumClass);
        for (String str : sourceStringSet) {
            try {
                Locale locale = Locale.US;
                locale.getClass();
                String upperCase = str.toUpperCase(locale);
                upperCase.getClass();
                enumSet.add(a(upperCase, targetEnumClass));
            } catch (Exception e) {
                BrazeLogger.INSTANCE.brazelog(a, BrazeLogger.Priority.E, e, new a(str));
            }
        }
        enumSet.getClass();
        return enumSet;
    }

    public static final <TargetEnum extends Enum<TargetEnum>> TargetEnum a(String enumValue, Class<TargetEnum> targetEnumClass) {
        enumValue.getClass();
        targetEnumClass.getClass();
        return (TargetEnum) Enum.valueOf(targetEnumClass, enumValue);
    }

    public static final Set<String> a(EnumSet<?> sourceEnumSet) {
        sourceEnumSet.getClass();
        ArrayList arrayList = new ArrayList(jz4.q(10, sourceEnumSet));
        Iterator<T> it = sourceEnumSet.iterator();
        while (it.hasNext()) {
            arrayList.add(((Enum) it.next()).name());
        }
        return CollectionsKt.Q0(arrayList);
    }
}
