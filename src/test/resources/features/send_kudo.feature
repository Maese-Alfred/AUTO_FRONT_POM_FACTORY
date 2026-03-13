# language: es

Característica: Envío de Kudos entre colaboradores
  Como colaborador de la organización
  Quiero enviar un kudo a un compañero
  Para reconocer su excelente trabajo

  Escenario: Enviar un kudo exitosamente
    Dado que el colaborador se encuentra en la página principal
    Cuando accede a la sección de Kudos
    Y selecciona como remitente "christopher@sofkianos.com"
    Y selecciona como destinatario "santiago@sofkianos.com"
    Y selecciona la categoría "Teamwork"
    Y escribe el mensaje "Excelente trabajo en el sprint POM"
    Y desliza el slider para enviar el kudo
    Entonces el kudo con mensaje "Excelente trabajo en el sprint POM" aparece en la lista de kudos
