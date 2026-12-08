 create database suivimed;
 use suivimed;
 
 create table soignant(
     id_soignant int primary key auto_increment,
     nom_soignant varchar(100) NOT NULL,
     prenom_soignant varchar(100) NOT NULL,
     email varchar(150) NOT NULL UNIQUE,
     mdp varchar(100) NOT NULL,
    role_soignant varchar(30),
	specialite varchar(100),
    telephone varchar(20));
    
    create table patient(
     id_patient int primary key auto_increment,
     id_soignant int,
     nom_patient varchar(100) NOT NULL,
     prenom_patient varchar(100) NOT NULL,
     date_naiss date NOT NULL,
     sexe char(1),
     telephone varchar(20),
     adresse varchar(50),
     date_inscription date,
     foreign key (id_soignant) references soignant(id_soignant));
     
     create table pathologie(
     id_pathologie int primary key auto_increment,
     nom_patho varchar(100),
     desc_patho text);
     
     create table patient_patho(
     id_patient int,
     id_pathologie int,
     date_diagnostic date,
     primary key (id_patient, id_pathologie),
     foreign key (id_patient) references patient(id_patient),
     foreign key (id_pathologie) references pathologie (id_pathologie));
     
     create table releve_mesure(
     id_mesure int primary key auto_increment,
     id_patient int,
     date_mesure datetime,
     glycemie decimal(4,2),
     tension_systolique int,
     tension_diastolique int,
     poids decimal(5,2),
     observations text,
     foreign key (id_patient) references patient (id_patient));
     
     create table traitement(
     id_traitement int primary key auto_increment,
     id_soignant int,
     id_patient int,
     medicament varchar(100),
     posologie varchar(100),
     date_debut date NOT NULL,
     date_fin date NOT NULL,
     statut  varchar(20),
     foreign key (id_soignant) references soignant(id_soignant),
     foreign key (id_patient) references patient(id_patient));
