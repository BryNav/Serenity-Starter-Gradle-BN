Feature: Formulario validacion proceso de logueo en banca web

  Scenario Outline: login incorrecto en banca web
    Given Cris ingresa "<usuario>" y "<contrasena>" incorrectos
    When Se encuentra en la banca web de personas
    Then Procedo a visualizar Tu usuario o contrasena estan incorrectos.ls
    Examples:
      | usuario       | contrasena   |
      | standard_user | secret_sauce |


  Scenario Outline: Cliente desea registrar un CNB
    Given el cliente inicia una solicitud CNB
    When confirma que tiene firma electronica
    Then visualiza el mensaje "Gracias por enviar tu solicitud"
    Examples:
      | cedula     | nom_ape     | correo                | celular    | nombrenegocio | ruc        | fechaNegocio | CallePrincipal | CalleSecundaria | NumeroLocal | dirNegocio |
      | 1308845260 | Cris Flores | cfcatupe2109@gmail.com | 0958951059 | bazartest    | 1308845260 | 09211989     | av napo        | upano           | s6360       | av mexico  |
