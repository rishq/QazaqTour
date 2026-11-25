package com.qazaqtour.qazaqtour.db;

import defpackage.fp6;
import defpackage.ggz;
import defpackage.lgz;
import defpackage.mgz;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0004H&¢\u0006\u0004\b\u000b\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, d2 = {"com/qazaqtour/qazaqtour/db/MetadataUpdater$DataManager", "Llgz;", "", "dbValue", "", "Lggz;", "getAllTrailAttributeUidsExceptDefault", "(Ljava/lang/String;)Ljava/util/List;", "Lfp6;", "countryList", "", "checkCountriesExist", "(Ljava/util/List;)V", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface MetadataUpdater$DataManager extends lgz {
    /* synthetic */ ggz checkAttributeExists(ggz ggzVar);

    /* synthetic */ ggz checkAttributeExistsAndIsActiveAndNamedCorrectlyAndOrdered(ggz ggzVar);

    void checkCountriesExist(List<fp6> countryList);

    @Override // defpackage.lgz
    /* synthetic */ void checkTrailAttributesExist(mgz mgzVar);

    List<ggz> getAllTrailAttributeUidsExceptDefault(String dbValue);

    @Override // defpackage.lgz
    /* synthetic */ void insertAttributesForTrailCanonicalId(long j, mgz mgzVar);

    /* synthetic */ void migrateBadTrailAttributes();

    /* synthetic */ void updateAttributeActive(ggz.b bVar, String str, boolean z);
}
