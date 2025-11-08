# PHASE 2 : HARMONISATION DES ENTITÉS

## 📋 Vue d'Ensemble

**Objectif** : Harmoniser toutes les entités pour utiliser les classes de base `BaseOpenmrsMetadata` et `BaseOpenmrsData`

**Bénéfices** :
- ✅ API cohérente pour tous les champs d'audit
- ✅ Utilisation de `LocalDateTime` au lieu de `Date`
- ✅ Champs `creator` standardisés (`Integer`)
- ✅ Facilite l'implémentation du DataSeeder
- ✅ Code DRY (Don't Repeat Yourself)

## 🎯 Classes de Base Créées

### ✅ BaseOpenmrsMetadata
**Pour** : Entités de métadonnées (types, configurations, etc.)
**Champs** :
- `creator` : Integer
- `dateCreated` : LocalDateTime
- `uuid` : String (36 chars)
- `retired` : Boolean
- `changedBy` : Integer
- `dateChanged` : LocalDateTime
- `retiredBy` : Integer
- `dateRetired` : LocalDateTime
- `retireReason` : String

**Hooks JPA** :
- `@PrePersist` : Initialise `dateCreated` et `uuid`
- `@PreUpdate` : Met à jour `dateChanged`

### ✅ BaseOpenmrsData
**Pour** : Entités de données (obs, encounters, orders, etc.)
**Champs** :
- `creator` : Integer
- `dateCreated` : LocalDateTime
- `uuid` : String (36 chars)
- `voided` : Boolean (au lieu de `retired`)
- `changedBy` : Integer
- `dateChanged` : LocalDateTime
- `voidedBy` : Integer
- `dateVoided` : LocalDateTime
- `voidReason` : String

**Hooks JPA** :
- `@PrePersist` : Initialise `dateCreated` et `uuid`
- `@PreUpdate` : Met à jour `dateChanged`

## 📊 Progression de l'Harmonisation

### ✅ Complètes (2/50+)

| Entité | Classe de Base | Status | Modifications Requises |
|--------|---------------|--------|------------------------|
| **Privilege** | BaseOpenmrsMetadata | ✅ TERMINÉ | - Supprimé champs dupliqués<br>- Corrigé PrivilegeService (Date → LocalDateTime) |
| **Role** | BaseOpenmrsMetadata | ✅ TERMINÉ | - Supprimé champs dupliqués<br>- Supprimé getters/setters uuid |

**Tests** : ✅ RoleServiceTest passe (BUILD SUCCESS)

### ⏳ En Attente - Métadonnées (à BaseOpenmrsMetadata)

| Entité | Localisation | Priorité | Notes |
|--------|--------------|----------|-------|
| **EncounterType** | entity/ | HAUTE | Type d'encounter |
| **EncounterRole** | entity/ | HAUTE | Rôle d'encounter |
| **ConceptClass** | entity/ | HAUTE | Classe de concept |
| **ConceptDatatype** | entity/ | HAUTE | Type de données concept |
| **FieldType** | entity/ | HAUTE | Type de champ de formulaire |
| **OrderType** | entity/ | HAUTE | Type de commande |
| **VisitType** | entity/ | HAUTE | Type de visite |
| **RelationshipType** | entity/ | HAUTE | Type de relation |
| **PatientIdentifierType** | entity/ | HAUTE | Type d'identifiant patient |
| **PersonAttributeType** | entity/ | HAUTE | Type d'attribut de personne |
| **ConceptMapType** | entity/ | MOYENNE | Type de mapping concept |
| **ConceptReferenceSource** | entity/ | MOYENNE | Source de référence concept |

### ⏳ En Attente - Données (à BaseOpenmrsData)

| Entité | Localisation | Priorité | Notes |
|--------|--------------|----------|-------|
| **User** | entity/ | HAUTE | Déjà `LocalDateTime`, a `creator` |
| **Person** | entity/ | HAUTE | Déjà `LocalDateTime`, a `creator` |
| **Patient** | entity/ | HAUTE | Déjà `LocalDateTime`, a `creator` |
| **Encounter** | entity/ | HAUTE | Déjà `LocalDateTime`, a `voided` |
| **Obs** | entity/ | HAUTE | À vérifier |
| **Concept** | entity/ | HAUTE | Déjà `LocalDateTime`, a `creator` |
| **Form** | entity/ | HAUTE | Déjà `LocalDateTime`, a `creator` |
| **Field** | entity/ | HAUTE | Déjà `LocalDateTime`, a `creator` |
| **Order** | entity/ | HAUTE | À vérifier |
| **Drug** | entity/ | HAUTE | Déjà `LocalDateTime`, a `creator` |
| **Visit** | entity/ | HAUTE | À vérifier |
| **Condition** | entity/ | HAUTE | À vérifier |
| **Diagnosis** | entity/ | HAUTE | À vérifier |

### 📝 Entités Spéciales (Peut-être pas de base)

| Entité | Raison | Stratégie |
|--------|--------|-----------|
| **PersonName** | Propriétés non-standard (`personGivenName`) | Laisser tel quel ou refactoriser séparément |
| **PersonAddress** | Structure différente | Laisser tel quel |
| **UserRole** | Table de jonction | Pas de champs d'audit |
| **RolePrivilege** | Table de jonction | Pas de champs d'audit |

## 🔧 Processus d'Harmonisation Standard

### Étape 1 : Identifier le Type
- **Métadonnées** (types, configurations) → `BaseOpenmrsMetadata`
- **Données** (obs, encounters, orders) → `BaseOpenmrsData`

### Étape 2 : Modifier l'Entité
```java
// AVANT
public class MyEntity {
    private String uuid = UUID.randomUUID().toString();
    private Date dateCreated = new Date();
    private Boolean retired = false;
    // getters/setters...
}

// APRÈS
public class MyEntity extends BaseOpenmrsMetadata {
    // Supprimer: uuid, dateCreated, retired, creator, etc.
    // Garder uniquement les champs spécifiques à l'entité
}
```

### Étape 3 : Nettoyer les Getters/Setters
- Supprimer tous les getters/setters pour champs hérités
- Garder uniquement ceux pour champs spécifiques

### Étape 4 : Mettre à Jour les Services
```java
// AVANT
entity.setDateCreated(new Date());

// APRÈS
entity.setDateCreated(LocalDateTime.now());
```

### Étape 5 : Tester
```bash
mvn clean test -Dtest=MyEntityTest
```

## 📈 Métriques de Progression

- **Total Entités** : ~50
- **Harmonisées** : 2 (4%)
- **Priorité HAUTE** : ~25
- **Priorité MOYENNE** : ~15
- **Spéciales (Skip)** : ~10

**Temps Estimé** :
- Par entité simple : 5-10 minutes
- Par entité complexe : 15-30 minutes
- **Total estimé** : 1-2 jours

## 🎯 Prochaines Étapes Immédiates

1. ✅ **Privilege** - TERMINÉ
2. ✅ **Role** - TERMINÉ
3. ⏳ **EncounterType** - EN COURS
4. ⏳ **EncounterRole**
5. ⏳ **ConceptClass**
6. ⏳ **ConceptDatatype**
7. ⏳ **FieldType**
8. ⏳ **OrderType**
9. ⏳ **VisitType**
10. ⏳ **PatientIdentifierType**

## ✅ Tests de Validation

Après chaque lot de 5-10 entités :
```bash
# Test complet
mvn clean test

# Test spécifique
mvn test -Dtest=RoleServiceTest,PrivilegeServiceTest
```

## 📝 Notes Importantes

1. **Ne pas toucher** aux entités qui fonctionnent déjà correctement si elles ne causent pas de problèmes de compilation dans DataSeeder

2. **Priorité** : Harmoniser d'abord les entités utilisées par DataSeeder (types, metadata)

3. **Prudence** : Certaines entités ont des champs calculés ou des logiques spéciales dans les setters

4. **Documentation** : Mettre à jour ce fichier après chaque entité terminée

---

**Dernière mise à jour** : 30 octobre 2025, 18:00
**Status global** : 🟢 Phase 2A en cours (2/50+ entités)
