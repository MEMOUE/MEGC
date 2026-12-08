# MANAGE-WB

> *Traduction française de la documentation d'origine. Les libellés de l'interface graphique (en **gras**) sont laissés en anglais, tels qu'ils apparaissent à l'écran.*

## Présentation

MANAGE-WB est un modèle d'équilibre général calculable (EGC, ou CGE en anglais) dynamique récursif, implémenté en GAMS et développé par la Banque mondiale pour l'analyse des politiques économiques à l'échelle de l'ensemble de l'économie, dans une grande variété de contextes nationaux.

À partir d'une matrice de comptabilité sociale (MCS, ou SAM en anglais) propre à un pays, construite à partir de la base de données GTAP et éventuellement affinée avec les comptes nationaux ou d'autres sources de données macroéconomiques, MANAGE-WB simule la manière dont les chocs externes et les chocs de politique, tels que les changements de politique commerciale, les taxes carbone, les programmes d'investissement public ou les dommages climatiques, se propagent à travers la production, les échanges, les marchés du travail et le revenu des ménages sur un horizon pluriannuel. Il produit des projections macroéconomiques et sectorielles année par année, par rapport à un scénario de référence.

Le modèle est piloté par une interface graphique qui guide l'utilisateur dans la préparation de la base de données, le calibrage du scénario de référence et la simulation de scénarios. Son architecture extensible de fichiers de chocs permet de définir de nouveaux scénarios de politique sans modifier le code central du modèle.

## Documentation

La documentation complète est disponible à l'adresse [https://www.worldbank.org/en/programs/economicpolicy-macro-modeling/cge](https://www.worldbank.org/en/programs/economicpolicy-macro-modeling/cge) (en anglais).

## Prise en main

### Prérequis

- Un ordinateur fonctionnant sous Windows
- Une installation fonctionnelle de GAMS, version 39 ou supérieure

### Installation

- Installez [GitHub Desktop](https://desktop.github.com/download/).
- À partir de [https://github.com/worldbank/MANAGE-WB](https://github.com/worldbank/MANAGE-WB), créez une copie locale du dépôt. Voici une façon de procéder :
  - Dans GitHub Desktop, choisissez File, puis Clone Repository.
  - Saisissez l'URL `https://github.com/worldbank/MANAGE-WB` et choisissez un chemin local (par exemple, créez un nouveau dossier).
  - Choisissez Clone.
  - Appuyez sur Fetch origin.
- Ouvrez le dossier que vous avez créé. Vous devriez y voir un sous-dossier nommé `MANAGE-WB`.
- Le dossier `MANAGE-WB` doit contenir les sous-dossiers et fichiers suivants.

![Contenu du dossier du dépôt MANAGE-WB](images/01-repo-folder-contents.png)
*Figure 1 : Contenu du dossier MANAGE-WB cloné.*
*Remarque : la disposition exacte du dossier peut dépendre de vos paramètres Windows.*

### Sigles utilisés dans ce manuel

- **GUI** : Graphical User Interface (interface graphique utilisateur)
- **GTAP** : Global Trade Analysis Project (la base de données source)
- **SAM** : Social Accounting Matrix (matrice de comptabilité sociale, MCS)
- **BaU** : Business as Usual (le scénario de référence, ou « statu quo »)
- **CCDR** : Climate Change and Development Report (rapport sur le climat et le développement)
- **AEZ** : Agro-Ecological Zone (zone agroécologique)
- **GDX** : GAMS Data Exchange (format natif des fichiers de données GAMS)
- **CNS** : Constrained Nonlinear System (système non linéaire contraint, un type de modèle/résolution GAMS)
- **MCP** : Mixed Complementarity Problem (problème de complémentarité mixte, un type de modèle/résolution GAMS)
- **DNLP** : Nonlinear Program with Discontinuous Derivatives (programme non linéaire à dérivées discontinues, un type de modèle/résolution GAMS)

Dans tout ce manuel, `xxx` désigne le code pays ISO à trois lettres (par exemple GHA pour le Ghana), et `yyy` désigne le suffixe que vous attribuez à une base de données GTAP lors de son chargement (voir *Charger les données GTAP*, étape 1b), par exemple 9, 11c ou 12.

## Utilisation

### Premier lancement de l'application

- Reportez-vous à la section 3, Model Implementation, de *MANAGE-WB Model Documentation* de Beyene, Britz, Christensen, Dudu et Galindev (2025).
- Lancez `manage.bat` en double-cliquant dessus. La fenêtre suivante s'ouvre :

![Fenêtre de démarrage de manage.bat](images/02-manage-bat-window.png)
*Figure 2 : Fenêtre qui s'ouvre au lancement de manage.bat.*

- Cliquer sur OK ouvre l'interface graphique (GUI) de MANAGE-WB :

![Fenêtre principale de l'interface MANAGE-WB](images/03-gui-main-window.png)
*Figure 3 : L'interface graphique de MANAGE-WB.*

- Reportez-vous à la section consacrée à l'interface graphique (Graphical User Interface) dans *MANAGE-WB Model Documentation* de Beyene, Britz, Christensen, Dudu et Galindev (2025).
- La capture d'écran ci-dessus montre deux options sous **Manage worksteps** (gérer les étapes de travail) :
  - Build data base (construire la base de données)
  - Simulation
- **Build data base** est actuellement sélectionné ; il propose trois options sous **Manage tasks** (gérer les tâches) :
  - **Load GTAP data** (charger les données GTAP), sélectionné dans la capture ci-dessus
  - **Prepare GTAP SAM** (préparer la MCS GTAP)
  - **Match to macro SAM** (ajuster à la MCS macroéconomique), non visible dans la capture ci-dessus

### Paramètres

- Cliquez sur Settings pour ouvrir la fenêtre suivante :

![Fenêtre Settings, onglet User Settings](images/04-settings-window.png)
*Figure 4 : La fenêtre Settings (paramètres).*

- Dans l'onglet **User Settings**, vous pouvez choisir l'un des cinq types d'utilisateur :
  - Exploiter (exploitation des résultats)
  - Runner (exécution)
  - Administrator (administrateur)
  - Developer (développeur)
  - Debugger (débogage)
- Dans l'onglet **GAMS**, saisissez le chemin de `GAMS.exe` si le champ est vide.

![Fenêtre Settings, onglet GAMS](images/05-settings-gams-tab.png)
*Figure 5 : L'onglet GAMS dans Settings.*

- Dans l'onglet **Other options**, remplacez l'éditeur de texte par défaut (`notepad.exe`) du champ Path to Editor par l'éditeur de votre choix. Dans l'exemple ci-dessous, GAMS Studio est sélectionné.

![Fenêtre Settings, onglet Other options](images/06-settings-other-options-tab.png)
*Figure 6 : L'onglet Other options dans Settings, avec GAMS Studio choisi comme éditeur.*

- Ces modifications, ainsi que toutes les autres apportées dans cette fenêtre, sont enregistrées dans `manage.ini` lorsque vous cliquez sur Save et fermez la fenêtre.
- Vous pouvez maintenant charger les données GTAP et construire une MCS propre au pays. Pour plus de détails, reportez-vous à *MANAGE-WB Model Documentation* de Beyene, Britz, Christensen, Dudu et Galindev (2025).

### Étape de travail « Build data base » (construire la base de données)

#### Charger les données GTAP (Load GTAP data)

- La capture ci-dessous montre que vous pouvez charger des données GTAP, par exemple GTAP11, GTAP12 et leurs variantes comme Power.
- Les fichiers ZIP contenant les données de base GTAP (GTAP Base Data), y compris les données AEZ, peuvent être sélectionnés à leur emplacement de stockage puis chargés en appuyant sur ![bouton de chargement](images/07-load-button-icon.png).
- Renseignez le champ Suffix to GTAP data, par exemple 11c ou 12. C'est le suffixe (`yyy`) qui apparaîtra ensuite dans les noms de fichiers en aval, comme `BaseBridge_xxx_GTAP_yyy.xlsx`.
- En appuyant sur **Start GAMS**, GAMS crée la base de données GTAP.

![Écran Load GTAP data avec Start GAMS](images/08-load-gtap-data-start-gams.png)
*Figure 7 : L'écran Load GTAP data.*

- Le résultat est un fichier GDX tel que `gtapData11c.gdx` ou `gtapData12.gdx`.
- `gtapData9.gdx` est déjà inclus dans le paquet.

#### Préparer la MCS GTAP (Prepare GTAP SAM)

- Sélectionnez maintenant **Prepare GTAP SAM**. L'écran suivant doit apparaître.
- Choisissez votre base de données dans le menu déroulant du champ **GTAP data base input**, c'est-à-dire gtapData12, gtapData11c ou gtapData9.
- gtapData9 étant inclus dans le paquet, il est sélectionné comme on le voit ci-dessous.

![Écran Prepare GTAP SAM avec le menu déroulant des bases de données](images/09-prepare-gtap-sam-dropdown.png)
*Figure 8 : L'écran Prepare GTAP SAM, avec gtapData9 choisi comme base de données d'entrée.*

- Dans le champ **Region(s)**, saisissez le code ISO à trois lettres du pays étudié, par exemple GHA pour le Ghana.
- Vous pouvez aussi examiner et ajuster les autres options disponibles dans cette fenêtre.
- Cliquer sur **Start GAMS** génère le fichier passerelle (bridge file) contenant une MCS pour le pays choisi, à partir de la base GTAP sélectionnée ci-dessus (gtapData9, gtapData11c ou gtapData12).
- Le message suivant doit alors s'afficher dans l'interface :

![Message de fin normale](images/10-prepare-gtap-sam-completion-message.png)
*Figure 9 : Message affiché lorsque Prepare GTAP SAM se termine correctement.*

- Si ce message apparaît, un dossier pour le pays choisi est créé dans le dossier `…\MANAGE-WB\reg`. Par exemple, un dossier GHA est créé avec :
  - `BaseBridge_GHA_GTAP_9.xlsx`
  - `SAM_GHA_GTAP.xlsx`

  tous deux dans `…\MANAGE-WB\reg\GHA`. Statut : Normal completion (fin normale).
- Le dossier GHA doit avoir le contenu suivant :

![Contenu du dossier GHA](images/11-gha-folder-contents.png)
*Figure 10 : Contenu du dossier propre au pays GHA.*

- Pour le contenu de `BaseBridge_xxx_GTAP_yyy.xlsx` et de `SAM_xxx_GTAP.xlsx`, reportez-vous à *MANAGE-WB Model Documentation* de Beyene, Britz, Christensen, Dudu et Galindev (2025).

#### Ajuster à la MCS macroéconomique (Match to macro SAM)

- Vous pouvez mettre à jour la MCS en sélectionnant **Match to macro SAM** dans l'interface.
- Apportez les modifications nécessaires dans `SAM_xxx_GTAP.xlsx` (le fichier créé à l'étape précédente). Les options possibles sont :
  - **Macro SAM** : mettre à jour la MCS macroéconomique, par exemple vers une année plus récente.
  - **SplitShr** : scinder un secteur en plusieurs secteurs, par exemple. Dans ce cas, vous devrez mettre à jour **Sets**.
  - **Fixes** : fixer certaines cellules de la MCS.
- Cliquez sur **Start GAMS** dans l'interface. Vos modifications de `SAM_xxx_GTAP.xlsx` sont lues et servent à mettre à jour et rééquilibrer `BaseBridge_xxx_GTAP_yyy.xlsx`.

### Étape de travail « Simulation »

Dans le menu **Manage worksteps**, l'option suivante est **Simulation**.

![Interface montrant l'étape Simulation et les paramètres généraux du Baseline](images/12-simulation-workstep-baseline-general-settings.png)
*Figure 11 : L'interface avec l'étape Simulation sélectionnée, montrant le panneau Manage tasks et l'onglet General settings du Baseline.*

**Simulation** propose quatre options sous **Manage tasks** :

- Baseline (scénario de référence)
- Simulation *(à ne pas confondre avec l'étape de travail Simulation ci-dessus : il s'agit ici d'une tâche à l'intérieur de cette étape)*
- Stochastic simulation (simulation stochastique, disponible uniquement lorsque le type d'utilisateur est Developer dans Settings)
- Sensitivity analysis (analyse de sensibilité, disponible uniquement lorsque le type d'utilisateur est Developer dans Settings)

#### Baseline (scénario de référence)

L'écran Baseline comporte les onglets suivants :

- **Toujours visibles :** General Settings, Baseline, Output, GAMS
- **Visibles selon les choix faits dans General Settings :** Options for damages, CCDR shock, Invest Link

La capture ci-dessus (figure 11) montre, dans l'onglet **General Settings**, les commandes de la simulation de référence :

- Country and time (pays et période)
- Shock (choc)
- Options
- GDP Composition dynamics (dynamique de la composition du PIB)

Dans l'onglet **Baseline**, vous trouverez les options suivantes pour construire le scénario de référence, comme le montre la capture ci-dessous :

- Data and checks (données et contrôles)
- Model configuration (configuration du modèle)
- Productivity (productivité)

![Options de l'onglet Baseline](images/13-baseline-tab-options.png)
*Figure 12 : L'onglet Baseline, avec les options Data and checks, Model configuration et Productivity.*

Pour activer l'onglet **Options for damages** (options des dommages), cochez Climate change damages sous Options, dans l'onglet General Settings. Vous verrez alors ceci :

![Onglet Options for damages](images/14-options-for-damages-tab.png)
*Figure 13 : L'onglet Options for damages.*

Pour activer l'onglet **CCDR shock**, choisissez ccdr comme fichier de choc dans le menu déroulant Shock File, sous Shock, dans l'onglet General Settings. Vous verrez alors ceci. Pour plus d'informations, reportez-vous à *MANAGE-WB Model Documentation* de Beyene, Britz, Christensen, Dudu et Galindev (2025).

![Onglet CCDR shock](images/15-ccdr-shock-tab.png)
*Figure 14 : L'onglet CCDR shock.*

Pour activer l'onglet **Invest Link** (lien avec le module d'investissement), cochez Invest Link sous Options, dans l'onglet General Settings. Vous verrez alors ceci. Pour plus d'informations, reportez-vous à *MANAGE-WB Model Documentation* de Beyene, Britz, Christensen, Dudu et Galindev (2025).

![Onglet Invest Link](images/16-invest-link-tab.png)
*Figure 15 : L'onglet Invest Link.*

L'onglet **Output** (sorties) contient les informations suivantes. Pour plus d'informations, reportez-vous à *MANAGE-WB Model Documentation*.

![Onglet Output](images/17-output-tab.png)
*Figure 16 : L'onglet Output.*

L'onglet **GAMS** propose de nombreuses options intégrées propres à GAMS, réparties en quatre colonnes principales :

- Options for listing (options du listing)
- Initialization (initialisation)
- Solver control (contrôle du solveur)
- Options for solve outputs (options des sorties de résolution)

![Options de l'onglet GAMS](images/18-gams-tab-options.png)
*Figure 17 : L'onglet GAMS, avec les quatre colonnes d'options GAMS intégrées.*

Par exemple, Solve Algorithm propose notamment les options CNS, MCP et DNLP. Pour plus d'informations, reportez-vous à *MANAGE-WB Model Documentation*.

Une fois vos choix faits dans ces onglets, appuyez sur **Start GAMS**. Le résultat est produit dans `…\MANAGE-WB\res\xxx` sous forme de fichier GDX, par exemple `…\MANAGE-WB\res\GHA\GHA_BaU.gdx`.

#### Simulation (tâche)

Les résultats de référence stockés dans `xxx_BaU.gdx` peuvent maintenant servir à diverses simulations contrefactuelles. Choisir **Simulation** sous Manage tasks affiche l'écran suivant :

![Écran de la tâche Simulation](images/19-simulation-task-screen.png)
*Figure 18 : L'écran de la tâche Simulation.*

- `GHA_BaU.gdx` est sélectionné comme fichier BaU (gdx).
- Le fichier de choc (Shock file (inc)) est par défaut `none.inc`, inclus dans le paquet et situé dans `…\MANAGE-WB\reg\xxx\sim`, avec plusieurs autres fichiers de choc prêts à l'emploi au même endroit.
- Vous pouvez choisir un autre fichier de choc dans le menu déroulant, ou modifier un fichier de choc existant selon vos besoins.
- `none.inc` et `empty.inc` sont tous deux fournis comme points de départ pour créer votre propre fichier de choc.
- Les résultats des simulations contrefactuelles sont stockés dans le dossier `res`, sous le nom du pays, sous forme de fichiers GDX.
- Pour plus d'informations sur les fichiers de choc, reportez-vous à *MANAGE-WB Model Documentation* de Beyene, Britz, Christensen, Dudu et Galindev (2025).

#### Exploiter les résultats (Exploit results)

Vous pouvez consulter et comparer les résultats de vos simulations en cliquant sur le bouton **Exploit results**. Plus d'informations sont données dans *MANAGE-WB Model Documentation* de Beyene, Britz, Christensen, Dudu et Galindev (2025).

## Contact

Pour toute question ou remarque, écrivez à [manage_wb@worldbank.org](mailto:manage_wb@worldbank.org).

## Licence

Ce projet est distribué sous la licence MIT, accompagnée de l'avenant [World Bank IGO Rider](https://github.com/worldbank/MANAGE-WB/blob/main/WB-IGO-RIDER.md). Cet avenant est purement procédural : il réserve l'ensemble des privilèges et immunités dont jouit la Banque mondiale, sans ajouter de restrictions aux droits accordés par la licence MIT. Veuillez lire ces deux fichiers avant toute utilisation, distribution ou contribution.

*Les textes juridiques `LICENSE` et `WB-IGO-RIDER.md` sont conservés dans leur version anglaise d'origine, qui seule fait foi.*
