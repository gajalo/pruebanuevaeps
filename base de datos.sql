CREATE SCHEMA `db_nuevaeps` ;

CREATE TABLE `db_nuevaeps`.`usuario` (
  `id_usuario` INT NOT NULL AUTO_INCREMENT,
  `nombre` VARCHAR(45) NULL,
  `correo` VARCHAR(100) NULL,
  `password_hash` VARCHAR(150) NULL,
  PRIMARY KEY (`id_usuario`));

CREATE TABLE `db_nuevaeps`.`medicamento` (
  `id_medicamento` INT NOT NULL AUTO_INCREMENT,
  `nombre` VARCHAR(45) NULL,
  `tipo_pos` TINYINT NULL,
  PRIMARY KEY (`id_medicamento`));

CREATE TABLE `db_nuevaeps`.`solicitud` (
  `id_solicitud` INT NOT NULL AUTO_INCREMENT,
  `fecha` DATETIME NULL DEFAULT NULL ,
  `numero_orden` VARCHAR(50) NULL,
  `direccion` VARCHAR(45) NULL,
  `telefono` VARCHAR(45) NULL,
  `correo_contacto` VARCHAR(100) NULL,
  `id_usuario` INT NOT NULL,
  PRIMARY KEY (`id_solicitud`),
  INDEX `fk_usuario_idx` (`id_usuario` ASC),
  CONSTRAINT `fk_usuario`
    FOREIGN KEY (`id_usuario`)
    REFERENCES `db_nuevaeps`.`usuario` (`id_usuario`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION);

 CREATE TABLE `db_nuevaeps`.`solicitud_medicamento` (
  `id_solicitud` INT NOT NULL,
  `id_medicamento` INT NOT NULL,
  PRIMARY KEY (`id_solicitud`, `id_medicamento`),
  INDEX `fk_medicamento_idx` (`id_medicamento` ASC),
  CONSTRAINT `fk_solicitud`
    FOREIGN KEY (`id_solicitud`)
    REFERENCES `db_nuevaeps`.`solicitud` (`id_solicitud`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_medicamento`
    FOREIGN KEY (`id_medicamento`)
    REFERENCES `db_nuevaeps`.`medicamento` (`id_medicamento`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION);
